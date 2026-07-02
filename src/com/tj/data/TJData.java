/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tj.data;

import com.tj.connection.DatabaseConnection;
import com.tj.model.ModelValues;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Mirza
 */
public class TJData {
    public void insertTrades(ModelValues data) throws SQLException, IOException {
        String sql = "insert into trade_entry(Date, Pair, TradeType, Result, GainAmount, Emotion) values (?,?,?,?,?,?)";
        PreparedStatement p = DatabaseConnection.getInstance().getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
        p.setString(1, data.getDateTime());
        p.setString(2, data.getPair());
        p.setString(3, data.getTradeType());
        p.setString(4, data.getResult());
        p.setInt(5, data.getGainAmount());
        p.setString(6, data.getEmotion());
        
        p.execute();
        ResultSet r = p.getGeneratedKeys();
        r.first();
        int tradeNumber = r.getInt(1);
        data.setTradeNumber(tradeNumber);
        r.close();
        p.close();
    }
    
    public void updateTrades(ModelValues data) throws SQLException, IOException {
            String sql = "update trade_entry set Date=?, Pair=?, TradeType=?, Result=?, GainAmount=?, Emotion=? where TradeNumber=? limit 1";
            PreparedStatement p = DatabaseConnection.getInstance().getConnection().prepareStatement(sql);
            p.setString(1, data.getDateTime());
            p.setString(2, data.getPair());
            p.setString(3, data.getTradeType());
            p.setString(4, data.getResult());
            p.setInt(5, data.getGainAmount());
            p.setString(6, data.getEmotion());
            p.setInt(7, data.getTradeNumber());
            p.execute();
            p.close();
        
    }
    
    public List<ModelValues> getTrades() throws SQLException {
        List<ModelValues> list = new ArrayList<>();
        String sql = "select * from trade_entry";
        PreparedStatement p = DatabaseConnection.getInstance().getConnection().prepareStatement(sql);
        ResultSet r = p.executeQuery();
        while (r.next()) {
            int tradeNumber = r.getInt("TradeNumber");
            String date = r.getString("Date");
            String pair = r.getString("Pair");
            String tradeType = r.getString("TradeType");
            String result = r.getString("Result");
            int gainAmount = r.getInt("GainAmount");
            String emotion = r.getString("Emotion");
            list.add(new ModelValues(tradeNumber, date, pair, tradeType, result, gainAmount, emotion));
        }
        r.close();
        p.close();
        return list;
    }
    
    public void deleteTrades(int tradeNumber) throws SQLException {
        String sql = "delete from trade_entry where TradeNumber=? limit 1";
        PreparedStatement p = DatabaseConnection.getInstance().getConnection().prepareStatement(sql);
        p.setInt(1, tradeNumber);
        p.execute();
        p.close();
    }
    
}
