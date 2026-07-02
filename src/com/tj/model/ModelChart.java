package com.tj.model;

import java.util.Map;


public class ModelChart {

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double[] getValues() {
        return values;
    }

    public void setValues(double[] values) {
        this.values = values;
    }

    public ModelChart(String label, double[] values) {
        this.label = label;
        this.values = values;
    }

    private String label;
    private double values[];
    private String month;
    private Map<String, Integer> emotionCounts;
           
    public double getMaxValues() {
        double max = 0;
        for (double v : values) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }
    public ModelChart(String month, Map<String, Integer> emotionCounts) {
        this.month = month;
        this.emotionCounts = emotionCounts;
    }

    public String getMonth() {
        return month;
    }

    public Map<String, Integer> getEmotionCounts() {
        return emotionCounts;
    }

}
