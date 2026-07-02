package com.tj.model;

import javax.swing.Icon;
import java.text.NumberFormat;
import java.util.Locale;

public class ModelCard {

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getValue() {
        return value;
    }

    public void setValues(double values) {
        this.value = value;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public ModelCard(String title, double numericValue, Icon icon) {
        this.title = title;
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.UK);
        this.value = currencyFormat.format(numericValue);
        this.icon = icon;
    }

    public ModelCard() {
    }

    private String title;
    private String value;
    private Icon icon;
}
