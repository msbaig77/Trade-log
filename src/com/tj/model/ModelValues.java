package com.tj.model;

import com.raven.table.model.TableRowData;

public class ModelValues extends TableRowData {

    public int getTradeNumber() {
        return tradeNumber;
    }

    public void setTradeNumber(int tradeNumber) {
        this.tradeNumber = tradeNumber;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getPair() {
        return pair;
    }

    public void setPair(String pair) {
        this.pair = pair;
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public int getGainAmount() {
        return gainAmount;
    }

    public void setGainAmount(int gainAmount) {
        this.gainAmount = gainAmount;
    }

    public String getEmotion() {
        return emotion;
    }

    public void setEmotion(String emotion) {
        this.emotion = emotion;
    }
    
    public ModelValues(int tradeNumber, String dateTime, String pair, String tradeType, String result, int gainAmount, String emotion){
        
        this.tradeNumber = tradeNumber;
        this.dateTime = dateTime;
        this.pair = pair;
        this.tradeType = tradeType;
        this.result = result;
        this.gainAmount = gainAmount;
        this.emotion = emotion;
       
   }

    public ModelValues(){
       
   }
    
    private int tradeNumber;
    private String dateTime;
    private String pair;
    private String tradeType;
    private String result;
    private int gainAmount;
    private String emotion;

    @Override
    public Object[] toTableRow() {
       return new Object[]{dateTime, pair, tradeType, result, gainAmount, emotion};
       
    }

    
}
