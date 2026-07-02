package com.tj.cell;

import com.raven.table.TableCustom;
import com.raven.table.cell.TableCustomCell;
import com.raven.table.model.TableRowData;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.tj.model.ModelValues;
import com.tj.data.TJData;
import java.io.IOException;
import java.sql.SQLException;

public class CellEmotion extends TableCustomCell {

    public CellEmotion() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        group = new javax.swing.ButtonGroup();
        jrHappy = new javax.swing.JRadioButton();
        jrUncertain = new javax.swing.JRadioButton();
        jrFOMO = new javax.swing.JRadioButton();
        jrSad = new javax.swing.JRadioButton();
        cmdSave = new javax.swing.JButton();

        group.add(jrHappy);
        jrHappy.setForeground(new java.awt.Color(50, 50, 50));
        jrHappy.setSelected(true);
        jrHappy.setText("Happy");
        jrHappy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrHappyActionPerformed(evt);
            }
        });

        group.add(jrUncertain);
        jrUncertain.setForeground(new java.awt.Color(50, 50, 50));
        jrUncertain.setText("Uncertain");
        jrUncertain.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrUncertainActionPerformed(evt);
            }
        });

        group.add(jrFOMO);
        jrFOMO.setForeground(new java.awt.Color(50, 50, 50));
        jrFOMO.setText("FOMO");
        jrFOMO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrFOMOActionPerformed(evt);
            }
        });

        group.add(jrSad);
        jrSad.setForeground(new java.awt.Color(50, 50, 50));
        jrSad.setText("Sad");
        jrSad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrSadActionPerformed(evt);
            }
        });

        cmdSave.setBackground(new java.awt.Color(0, 204, 204));
        cmdSave.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cmdSave.setForeground(new java.awt.Color(50, 50, 50));
        cmdSave.setText("Save");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(cmdSave))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jrHappy)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jrSad))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jrUncertain)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jrFOMO)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrHappy, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrSad, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrUncertain, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrFOMO, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(cmdSave)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jrHappyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrHappyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrHappyActionPerformed

    private void jrFOMOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrFOMOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrFOMOActionPerformed

    private void jrUncertainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrUncertainActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrUncertainActionPerformed

    private void jrSadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrSadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrSadActionPerformed

    private void addEventSave(TableCustom table) {
        cmdSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                table.stopCellEditing();
                int row = getRow();
                String date=table.getValueAt(row, 0).toString();
                String pair=table.getValueAt(row, 1).toString();
                String tradeType=table.getValueAt(row, 2).toString();
                String result=table.getValueAt(row, 3).toString();
                int gainAmount=Integer.parseInt(table.getValueAt(row, 4).toString());
                String emotion=table.getValueAt(row, 5).toString();
                ModelValues trade_entry = (ModelValues) table.getModelData(row);
                ModelValues data = new ModelValues(trade_entry.getTradeNumber(), date, pair, tradeType, result, gainAmount, emotion);
                try {
                    if (trade_entry.getTradeNumber() == 0) {
                        //  Insert
                        new TJData().insertTrades(data);
                        
                        table.updateModelData(row, data);
                    } else {
                        //  Update
                        new TJData().updateTrades(data);
                        table.updateModelData(row, data);
                    }
                } catch (IOException | SQLException e) {
                    System.err.println(e);
                }
            }
        });
    }
    
    @Override
    public void setData(Object o) {
        String selectedOption = o.toString();
        switch (selectedOption) {
            case "Happy":
                jrHappy.setSelected(true);
                break;
            case "Uncertain":
                jrUncertain.setSelected(true);
                break;
            case "Fear of missing out":
                jrFOMO.setSelected(true);
                break;
            case "Sad":
                jrSad.setSelected(true);
                break;
            default:
                break;
        }
    }

    @Override
    public Object getData() {
        if (jrHappy.isSelected()) {
            return "Happy";
        } else if (jrUncertain.isSelected()) {
            return "Uncertain";
        } else if (jrFOMO.isSelected()) {
            return "Fear of missing out";
        } else if (jrSad.isSelected()) {
            return "Sad";
        } 
        return null;
    }

    @Override
    public TableCustomCell createComponentCellEditor(TableCustom tc, TableRowData trd, Object o, int i, int i1) {
        CellEmotion cell = new CellEmotion();
        cell.setData(o);
        cell.addEventSave(tc);
        return cell;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdSave;
    private javax.swing.ButtonGroup group;
    private javax.swing.JRadioButton jrFOMO;
    private javax.swing.JRadioButton jrHappy;
    private javax.swing.JRadioButton jrSad;
    private javax.swing.JRadioButton jrUncertain;
    // End of variables declaration//GEN-END:variables
}
