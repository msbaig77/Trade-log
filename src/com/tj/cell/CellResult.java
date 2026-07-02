package com.tj.cell;

import com.raven.table.TableCustom;
import com.raven.table.cell.TableCustomCell;
import com.raven.table.model.TableRowData;

public class CellResult extends TableCustomCell {

    public CellResult() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        group = new javax.swing.ButtonGroup();
        jrProfit = new javax.swing.JRadioButton();
        jrLoss = new javax.swing.JRadioButton();

        group.add(jrProfit);
        jrProfit.setForeground(new java.awt.Color(50, 50, 50));
        jrProfit.setSelected(true);
        jrProfit.setText("Profit");
        jrProfit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrProfitActionPerformed(evt);
            }
        });

        group.add(jrLoss);
        jrLoss.setForeground(new java.awt.Color(50, 50, 50));
        jrLoss.setText("Loss");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jrProfit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jrLoss)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrProfit, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrLoss, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jrProfitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrProfitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrProfitActionPerformed

    @Override
    public void setData(Object o) {
        if (o.toString().equals("Profit")) {
            jrProfit.setSelected(true);
        } else {
            jrLoss.setSelected(true);
        }
    }

    @Override
    public Object getData() {
        return jrProfit.isSelected() ? "Profit" : "Loss";
    }

    @Override
    public TableCustomCell createComponentCellEditor(TableCustom tc, TableRowData trd, Object o, int i, int i1) {
        CellResult cell = new CellResult();
        cell.setData(o);
        return cell;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup group;
    private javax.swing.JRadioButton jrLoss;
    private javax.swing.JRadioButton jrProfit;
    // End of variables declaration//GEN-END:variables
}
