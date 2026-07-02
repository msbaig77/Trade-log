/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.tj.form;

import com.tj.cell.CellAction;
import com.tj.cell.CellDate;
import com.tj.cell.CellGainAmount;
import com.tj.cell.CellPair;
import com.tj.cell.CellResult;
import com.tj.cell.CellTradeType;
import com.tj.cell.CellEmotion;
import com.tj.connection.DatabaseConnection;
import com.tj.model.ModelValues;
import com.tj.data.TJData;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

/**
 *
 * @author Mirza
 */

public class Form2 extends javax.swing.JPanel {

    /**
     * Creates new form Form2
     */
    public Form2() {
        initComponents();
        setOpaque(false);
        table1.addTableStyle(jScrollPane1);
        initDataTable();
        
        
    }
    
    private void addTrade(String date, String pair, String tradeType, String result, int gainAmount, String emotion) {
    String query = "INSERT INTO trade_entry (Date, Pair, TradeType, Result, GainAmount, Emotion) VALUES (?, ?, ?, ?, ?, ?)";
    try (Connection connection = DatabaseConnection.getInstance().getConnection();
         PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, date);
        stmt.setString(2, pair);
        stmt.setString(3, tradeType);
        stmt.setString(4, result);
        stmt.setInt(5, gainAmount);
        stmt.setString(6, emotion);
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "Trade added successfully.");
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error adding trade: " + e.getMessage());
        }
    }
private void editTrade(int tradeNumber, String date, String pair, String tradeType, String result, int gainAmount, String emotion) {
    String query = "UPDATE trade_entry SET Date = ?, Pair = ?, TradeType = ?, Result = ?, GainAmount = ?, Emotion = ? WHERE TradeNumber = ?";
    try (Connection connection = DatabaseConnection.getInstance().getConnection();
         PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, date);
        stmt.setString(2, pair);
        stmt.setString(3, tradeType);
        stmt.setString(4, result);
        stmt.setInt(5, gainAmount);
        stmt.setString(6, emotion);
        stmt.setInt(7, tradeNumber);
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "Trade updated successfully.");
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error updating trade: " + e.getMessage());
        }
    }
    
    private void deleteTrade(int tradeNumber) {
    String query = "DELETE FROM trade_entry WHERE TradeNumber = ?";
    try (Connection connection = DatabaseConnection.getInstance().getConnection();
         PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setInt(1, tradeNumber);
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "Trade deleted successfully.");
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error deleting trade: " + e.getMessage());
    }
}
    private void refreshTable() {
    String query = "SELECT * FROM trade_entry";
    try (Connection connection = DatabaseConnection.getInstance().getConnection();
         Statement stmt = connection.createStatement();
         ResultSet rs = stmt.executeQuery(query)) {

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) table1.getModel();
        model.setRowCount(0); // Clear existing rows

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("TradeNumber"),
                rs.getDate("Date"),
                rs.getString("Pair"),
                rs.getString("TradeType"),
                rs.getString("Result"),
                rs.getInt("GainAmount"),
                rs.getString("Emotion")
            });
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error refreshing table: " + e.getMessage());
    }
}
 
    private void initDataTable() {
        table1.addTableCell(new CellAction(), 6);
        table1.addTableCell(new CellGainAmount(), 4);
        table1.addTableCell(new CellTradeType(), 2);
        table1.addTableCell(new CellDate(), 0);
        table1.addTableCell(new CellPair(), 1);
        table1.addTableCell(new CellResult(), 3);
        table1.addTableCell(new CellEmotion(), 5);
        
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (ModelValues trade_entry : new TJData().getTrades()) {
                        table1.addRow(trade_entry, false);
                    }
                } catch (SQLException e) {
                    System.err.println(e);
                }
            }
        }).start();
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow2 = new com.tj.swing.PanelShadow();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new com.tj.swing.Table();
        cmdAddNew = new com.tj.swing.Button();

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Pair", "Trade Type", "Result", "Gain £", "Emotion", "Action"
            }
        ));
        table1.setToolTipText("");
        jScrollPane1.setViewportView(table1);
        if (table1.getColumnModel().getColumnCount() > 0) {
            table1.getColumnModel().getColumn(5).setPreferredWidth(83);
            table1.getColumnModel().getColumn(6).setMinWidth(75);
            table1.getColumnModel().getColumn(6).setPreferredWidth(75);
            table1.getColumnModel().getColumn(6).setMaxWidth(75);
        }

        cmdAddNew.setBackground(new java.awt.Color(0, 204, 204));
        cmdAddNew.setForeground(new java.awt.Color(0, 0, 0));
        cmdAddNew.setText("+ Add New");
        cmdAddNew.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cmdAddNew.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddNewActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmdAddNew, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 960, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(cmdAddNew, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 14, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdAddNewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddNewActionPerformed
        table1.insertRowWithEdit(new ModelValues(0, "", "", "", "", 0, ""), 0, true);
    }//GEN-LAST:event_cmdAddNewActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.tj.swing.Button cmdAddNew;
    private javax.swing.JScrollPane jScrollPane1;
    private com.tj.swing.PanelShadow panelShadow2;
    private com.tj.swing.Table table1;
    // End of variables declaration//GEN-END:variables
}
