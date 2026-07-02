/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.tj.form;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Mirza
 */

public class Form4 extends JPanel {
    
    public Form4() {
        initComponents();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        add(createHeader(), BorderLayout.NORTH);
        add(createCardPanel(), BorderLayout.CENTER);
    }

     private JPanel createHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Knowledge Hub: Empower Your Learning Journey");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Unlock the Door to Success with Our Educational Series");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setHorizontalAlignment(SwingConstants.LEFT);

        // Add to Header
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(Color.WHITE);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        headerPanel.add(textPanel, BorderLayout.CENTER);
        return headerPanel;
    }

    private JPanel createCardPanel() {
    JPanel cardPanel = new JPanel(new GridLayout(1, 4, 15, 15));
    cardPanel.setBackground(Color.WHITE);
    cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // Unique data for each course
    cardPanel.add(createCard(
            "Trading Essentials 101",
            "Building a solid foundation for trading success.",
            "James Rodriguez", "Analyst", "trading_basics.png",
            new String[]{"Understand stock trading", "Learn market trends", "Manage risks effectively"},
            "4 hours", "Beginner"
    ));

    cardPanel.add(createCard(
            "Strategies Unleashed",
            "Take your trading to the next level with proven strategies.",
            "Alex Brush", "Strategist", "strategies_unleashed.png",
            new String[]{"Advanced trading strategies", "Maximize portfolio growth", "Minimize losses"},
            "6 hours", "Intermediate"
    ));

    cardPanel.add(createCard(
            "Market Analysis Demystified",
            "Learn to interpret trends and make informed decisions.",
            "Sarah Richards", "Educator", "market_analysis.png",
            new String[]{"Read market charts", "Analyze financial data", "Predict trends"},
            "5 hours", "Intermediate"
    ));

    cardPanel.add(createCard(
            "Risk Management Mastery",
            "Understand protective strategies for a resilient portfolio.",
            "Michael Chang", "Risk Management Expert", "risk_management.png",
            new String[]{"Implement stop-loss strategies", "Diversify portfolios", "Reduce exposure risks"},
            "3 hours", "Advanced"
    ));

    return cardPanel;
}


   private JPanel createCard(String title, String description, String author, String role, String imageName, 
                          String[] bulletPoints, String duration, String difficulty) {
    JPanel card = new JPanel();
    card.setLayout(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

    // Image Section
    JLabel imageLabel = new JLabel();
    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
    try {
        ImageIcon icon = new ImageIcon(getClass().getResource("/com/raven/icon/" + imageName));
        Image scaledImage = icon.getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));
    } catch (Exception e) {
        imageLabel.setText("Image not found");
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
    }

    // Content Section
    JPanel contentPanel = new JPanel();
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
    contentPanel.setBackground(Color.WHITE);
    contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JLabel titleLabel = new JLabel("<html><b>" + title + "</b></html>");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

    JLabel descriptionLabel = new JLabel("<html><p>" + description + "</p></html>");
    descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 12));

    JLabel authorLabel = new JLabel("Author: " + author + " - " + role);
    authorLabel.setFont(new Font("Arial", Font.ITALIC, 10));

    // Add bullet points
    StringBuilder bulletList = new StringBuilder("<html><ul>");
    for (String point : bulletPoints) {
        bulletList.append("<li>").append(point).append("</li>");
    }
    bulletList.append("</ul></html>");
    JLabel bulletPointsLabel = new JLabel(bulletList.toString());
    bulletPointsLabel.setFont(new Font("Arial", Font.PLAIN, 12));

    JLabel durationLabel = new JLabel("Duration: " + duration);
    durationLabel.setFont(new Font("Arial", Font.PLAIN, 12));

    JLabel difficultyLabel = new JLabel("Difficulty: " + difficulty);
    difficultyLabel.setFont(new Font("Arial", Font.PLAIN, 12));

    JButton learnMoreButton = new JButton("Learn More");
    learnMoreButton.setFont(new Font("Arial", Font.PLAIN, 12));

    // Add elements to content panel
    contentPanel.add(titleLabel);
    contentPanel.add(Box.createVerticalStrut(5)); // Spacing
    contentPanel.add(descriptionLabel);
    contentPanel.add(Box.createVerticalStrut(5));
    contentPanel.add(authorLabel);
    contentPanel.add(Box.createVerticalStrut(10)); // Extra spacing
    contentPanel.add(bulletPointsLabel);
    contentPanel.add(Box.createVerticalStrut(5));
    contentPanel.add(durationLabel);
    contentPanel.add(Box.createVerticalStrut(5));
    contentPanel.add(difficultyLabel);
    contentPanel.add(Box.createVerticalStrut(10));
    contentPanel.add(learnMoreButton);

    card.add(imageLabel, BorderLayout.NORTH);
    card.add(contentPanel, BorderLayout.CENTER);

    return card;
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setMaximumSize(new java.awt.Dimension(5, 32767));
        setPreferredSize(new java.awt.Dimension(100, 100));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
 
}

