package com.tj.form;

import com.tj.model.ModelChart;
import com.tj.connection.DatabaseConnection;
import java.awt.Color;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.tj.model.ModelCard;
import com.tj.chart.Chart;



public class Form1 extends javax.swing.JPanel {
    private com.tj.component.Card profitCard;
    
    public Form1() {
        initComponents();
        setOpaque(false);
        init();
        fetchTotalBalance();
    }
        private void fetchTotalBalance() {
        double totalBalance = 0.0;
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            PreparedStatement ps = db.getConnection().prepareStatement(
                "SELECT SUM(GainAmount) AS TotalProfit FROM trade_entry WHERE Result = 'Profit'"
            );
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                totalBalance = rs.getDouble("TotalProfit");
            }

            // Ensure profitCard is initialized
            if (profitCard == null) {
                profitCard = new com.tj.component.Card();
                profitCard.setBounds(20, 65, 340, 165); // Adjust dimensions
                profitCard.setColorGradient(new java.awt.Color(0, 0, 255));
                profitCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 225), 0, true)); // Rounded edges
                add(profitCard); // Add to the panel
            }

            // Set data for the profit card
            profitCard.setData(new ModelCard(
                "Total Balance",
                totalBalance, // £ formatted profit
                new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/wallet.png"))
            ));

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Total Balance from Database: " + totalBalance);
    }

    private void init() {
       
        // Fetch and display win rate on gaugeChart1
        try {
            double winRate = getWinRateFromDatabase();
            gaugeChart1.setValueWithAnimation((int) winRate);
        } catch (SQLException e) {
            System.err.println("Error fetching win rate: " + e);
        }
        
        // Fetch and display win rate on gaugeChart2
        try {
            double lossRate = getLossRateFromDatabase();
            gaugeChart2.setValueWithAnimation((int) lossRate);
        } catch (SQLException e) {
            System.err.println("Error fetching loss rate: " + e);
        }
        
        // Fetch and display profit factor on gaugeChart3.
        // Profit factor is a ratio (gross profit / gross loss), not a percentage,
        // so it cannot use the default 0-100% gauge scale like win/loss rate do.
        // We scale by 10 to keep one decimal place of precision (e.g. 1.8x),
        // display it with an "x" suffix, and cap the gauge at 5.0x — profit factors
        // above 5 are rare and the gauge needle would otherwise be meaningless past
        // that point. The number itself is not capped, only the needle position.
        try {
            double profitFactor = getProfitFactorFromDatabase();
            gaugeChart3.setMaximum(50); // 5.0x cap, scaled by 10
            gaugeChart3.setSuffix("x");
            gaugeChart3.setDisplayDivisor(10);
            int scaledValue = (int) Math.round(profitFactor * 10);
            gaugeChart3.setValueWithAnimation(scaledValue);
        } catch (SQLException e) {
            System.err.println("Error fetching profitFactor: " + e);
        }
               
        // Initialize and configure barChart
        barChart.addLegend("Gains", new Color(46, 204, 113), new Color(60, 220, 130));
        barChart.addLegend("Loss",  new Color(231, 76, 60),  new Color(245, 130, 120));
        try {
         List<ModelChart> data = getData();
         for (ModelChart mc : data) {
        barChart.addData(mc); }
          barChart.start();
        } catch (SQLException e) {
                System.err.println("Error fetching data for bar chart: " + e);
                }

        // Initialize and configure barChart1 for emotions
        barChart1.addLegend("Happy",     new Color(255, 223, 0), new Color(255, 223, 0));
        barChart1.addLegend("Sad",       new Color(52, 152, 219), new Color(52, 152, 219));
        barChart1.addLegend("Uncertain", new Color(127, 140, 141), new Color(127, 140, 141));
        barChart1.addLegend("Fear of Missing Out",      new Color( 230, 126, 34), new Color(230, 126, 34));
            try {
            List<ModelChart> data = getDataOfEmotions();
                for (ModelChart mc : data) {
        barChart1.addData(mc); }
        barChart1.start(); } catch (SQLException e) {
            System.err.println("Error fetching data for emotions chart: " + e); }
    }

    private List<ModelChart> getDataOfEmotions() throws SQLException {
    List<ModelChart> data = new ArrayList<>();
    String sql = "SELECT DATE_FORMAT(`Date`, '%M') AS Month, "
               + "       SUM(CASE WHEN Emotion = 'Happy' THEN 1 ELSE 0 END) AS HappyCount, "
               + "       SUM(CASE WHEN Emotion = 'Uncertain' THEN 1 ELSE 0 END) AS UncertainCount, "
               + "       SUM(CASE WHEN Emotion = 'FOMO' THEN 1 ELSE 0 END) AS FomoCount, "
               + "       SUM(CASE WHEN Emotion = 'Sad' THEN 1 ELSE 0 END) AS SadCount "
               + "FROM trade_entry "
               + "WHERE `Date` >= DATE_SUB(CURDATE(), INTERVAL 6 MONTH) "
               + "GROUP BY Month "
               + "ORDER BY STR_TO_DATE(Month, '%M')";

    try (PreparedStatement p = DatabaseConnection.getInstance()
            .getConnection().prepareStatement(sql);
         ResultSet r = p.executeQuery()) {
        
        while (r.next()) {
            String month  = r.getString("Month");
            int happy     = r.getInt("HappyCount");
            int uncertain = r.getInt("UncertainCount");
            int fomo      = r.getInt("FomoCount");
            int sad       = r.getInt("SadCount");
            
            // Pass all four counts as an array (in the same order you add legends below).
            data.add(new ModelChart(month, new double[]{happy, uncertain, fomo, sad}));
        }
    }
           return data;
    }
      
      private List<ModelChart> getData() throws SQLException {
    List<ModelChart> data = new ArrayList<>();
    String sql =
        "SELECT "
      + "  MONTHNAME(MIN(`Date`)) AS Month, "
      + "  SUM(CASE WHEN GainAmount >= 0 THEN GainAmount ELSE 0 END) AS Gains, "
      + "  ABS(SUM(CASE WHEN GainAmount < 0 THEN GainAmount ELSE 0 END)) AS Loss "
      + "FROM trade_entry "
      + "WHERE `Date` >= DATE_SUB(CURDATE(), INTERVAL 7 MONTH) "
      + "GROUP BY YEAR(`Date`), MONTH(`Date`) "
      + "ORDER BY YEAR(`Date`), MONTH(`Date`)";
    try (PreparedStatement p = DatabaseConnection
                                .getInstance()
                                .getConnection()
                                .prepareStatement(sql);
         ResultSet r = p.executeQuery()) {
        while (r.next()) {
            String month = r.getString("Month");  
            double gains = r.getDouble("Gains");  
            double loss  = r.getDouble("Loss");   
             data.add(new ModelChart(month, new double[]{gains, loss}));
        }
    }
    return data;
}

    private List<ModelChart> getDataOfBalance() throws SQLException {
        List<ModelChart> data = new ArrayList<>();
        // To be added for future scope
        return data;
    }
    
    private double getWinRateFromDatabase() throws SQLException {
        String sql = "SELECT (COUNT(CASE WHEN Result = 'Profit' THEN 1 END) / COUNT(*)) * 100 AS WinRate FROM tradejournaldb.trade_entry";
        try (PreparedStatement statement = DatabaseConnection.getInstance().getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getDouble("WinRate");
            }
        }
        return 0; // Default win rate
    }
    
    private double getLossRateFromDatabase() throws SQLException {
        String sql = "SELECT (COUNT(CASE WHEN Result = 'Loss' THEN 1 END) / COUNT(*)) * 100 AS LossRate FROM tradejournaldb.trade_entry";
        try (PreparedStatement statement = DatabaseConnection.getInstance().getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getDouble("LossRate");
            }
        }
        return 0; // Default loss rate
    }
    
    private double getProfitFactorFromDatabase() throws SQLException {
        String sql = "SELECT\n"
                + "    SUM(CASE WHEN Result = 'Profit' THEN GainAmount ELSE 0 END) AS TotalProfit,\n"
                + "    SUM(CASE WHEN Result = 'Loss' THEN GainAmount ELSE 0 END) AS TotalLoss,\n"
                + "    CASE \n"
                + "        WHEN SUM(CASE WHEN Result = 'Loss' THEN GainAmount ELSE 0 END) = 0 THEN NULL\n"
                + "        ELSE ABS(SUM(CASE WHEN Result = 'Profit' THEN GainAmount ELSE 0 END) / \n"
                + "             SUM(CASE WHEN Result = 'Loss' THEN GainAmount ELSE 0 END))\n"
                + "    END AS ProfitFactor\n"
                + "FROM\n"
                + "    tradejournaldb.trade_entry;";
        try (PreparedStatement statement = DatabaseConnection.getInstance().getConnection().prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getDouble("ProfitFactor");
            }
        }
        return 0; // Default profit factor
    }
    
    


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lbTitle = new javax.swing.JLabel();
        lbValues = new javax.swing.JLabel();
        lbIcon = new javax.swing.JLabel();
        lbPer = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lbTitle1 = new javax.swing.JLabel();
        lbValues1 = new javax.swing.JLabel();
        lbIcon1 = new javax.swing.JLabel();
        panelShadow1 = new com.tj.swing.PanelShadow();
        gaugeChart1 = new com.tj.chart.GaugeChart();
        jLabel1 = new javax.swing.JLabel();
        panelShadow2 = new com.tj.swing.PanelShadow();
        gaugeChart2 = new com.tj.chart.GaugeChart();
        jLabel8 = new javax.swing.JLabel();
        panelShadow3 = new com.tj.swing.PanelShadow();
        gaugeChart3 = new com.tj.chart.GaugeChart();
        jLabel15 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        panelShadow5 = new com.tj.swing.PanelShadow();
        barChart = new com.tj.chart.Chart();
        jLabel24 = new javax.swing.JLabel();
        panelShadow6 = new com.tj.swing.PanelShadow();
        barChart1 = new com.tj.chart.Chart();
        jLabel25 = new javax.swing.JLabel();

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitle.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(225, 225, 225));
        lbTitle.setText("Title");

        lbValues.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        lbValues.setForeground(new java.awt.Color(225, 225, 225));
        lbValues.setText("Values");

        lbIcon.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lbPer.setForeground(new java.awt.Color(255, 255, 255));
        lbPer.setText("0%");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lbPer))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbTitle)
                            .addComponent(lbValues))
                        .addGap(18, 18, 18)
                        .addComponent(lbIcon, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbValues))
                    .addComponent(lbIcon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addComponent(lbPer, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel2.setMaximumSize(new java.awt.Dimension(340, 165));
        jPanel2.setPreferredSize(new java.awt.Dimension(340, 165));

        lbTitle1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        lbTitle1.setText("Title");

        lbValues1.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        lbValues1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbValues1.setText("Values");

        lbIcon1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbIcon1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/wallet.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbIcon1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbValues1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(lbTitle1)))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lbTitle1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbValues1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(lbIcon1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        panelShadow1.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart1.setColor1(new java.awt.Color(255, 255, 255));
        gaugeChart1.setColor2(new java.awt.Color(39, 174, 96));
        gaugeChart1.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(97, 97, 97));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Win Rate %");

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                        .addComponent(gaugeChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(157, 157, 157))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(gaugeChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelShadow2.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart2.setColor1(new java.awt.Color(255, 255, 255));
        gaugeChart2.setColor2(new java.awt.Color(248, 78, 78));
        gaugeChart2.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(97, 97, 97));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Loss Rate %");

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                    .addComponent(gaugeChart2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow2Layout.createSequentialGroup()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gaugeChart2, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelShadow3.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart3.setColor1(new java.awt.Color(255, 255, 255));
        gaugeChart3.setColor2(new java.awt.Color(150, 56, 248));
        gaugeChart3.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jLabel15.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(97, 97, 97));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Profit Factor");

        javax.swing.GroupLayout panelShadow3Layout = new javax.swing.GroupLayout(panelShadow3);
        panelShadow3.setLayout(panelShadow3Layout);
        panelShadow3Layout.setHorizontalGroup(
            panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(gaugeChart3, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        panelShadow3Layout.setVerticalGroup(
            panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow3Layout.createSequentialGroup()
                .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(gaugeChart3, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jLabel23.setFont(new java.awt.Font("sansserif", 1, 15)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(56, 56, 56));
        jLabel23.setText("Account Performance");
        jLabel23.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));

        panelShadow5.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        javax.swing.GroupLayout panelShadow5Layout = new javax.swing.GroupLayout(panelShadow5);
        panelShadow5.setLayout(panelShadow5Layout);
        panelShadow5Layout.setHorizontalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(barChart, javax.swing.GroupLayout.PREFERRED_SIZE, 940, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        panelShadow5Layout.setVerticalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow5Layout.createSequentialGroup()
                .addComponent(barChart, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel24.setFont(new java.awt.Font("sansserif", 1, 15)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(56, 56, 56));
        jLabel24.setText("Gains/Loss Chart  ");
        jLabel24.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));

        panelShadow6.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        javax.swing.GroupLayout panelShadow6Layout = new javax.swing.GroupLayout(panelShadow6);
        panelShadow6.setLayout(panelShadow6Layout);
        panelShadow6Layout.setHorizontalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(barChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 940, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelShadow6Layout.setVerticalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(barChart1, javax.swing.GroupLayout.DEFAULT_SIZE, 394, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel25.setFont(new java.awt.Font("sansserif", 1, 15)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(56, 56, 56));
        jLabel25.setText("Emotions Chart  ");
        jLabel25.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24)
                            .addComponent(jLabel25)
                            .addComponent(panelShadow5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel23)
                .addGap(2, 2, 2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelShadow3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelShadow2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(jLabel24)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelShadow5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel25)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.tj.chart.Chart barChart;
    private com.tj.chart.Chart barChart1;
    private com.tj.chart.GaugeChart gaugeChart1;
    private com.tj.chart.GaugeChart gaugeChart2;
    private com.tj.chart.GaugeChart gaugeChart3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lbIcon;
    private javax.swing.JLabel lbIcon1;
    private javax.swing.JLabel lbPer;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbTitle1;
    private javax.swing.JLabel lbValues;
    private javax.swing.JLabel lbValues1;
    private com.tj.swing.PanelShadow panelShadow1;
    private com.tj.swing.PanelShadow panelShadow2;
    private com.tj.swing.PanelShadow panelShadow3;
    private com.tj.swing.PanelShadow panelShadow5;
    private com.tj.swing.PanelShadow panelShadow6;
    // End of variables declaration//GEN-END:variables
}
