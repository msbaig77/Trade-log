package com.tj.cell;

import com.raven.table.TableCustom;
import com.raven.table.cell.TableCustomCell;
import com.raven.table.model.TableRowData;

public class CellTradeType extends TableCustomCell {

    public CellTradeType() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        group = new javax.swing.ButtonGroup();
        jrBuy = new javax.swing.JRadioButton();
        jrSell = new javax.swing.JRadioButton();

        group.add(jrBuy);
        jrBuy.setForeground(new java.awt.Color(50, 50, 50));
        jrBuy.setSelected(true);
        jrBuy.setText("Buy");
        jrBuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrBuyActionPerformed(evt);
            }
        });

        group.add(jrSell);
        jrSell.setForeground(new java.awt.Color(50, 50, 50));
        jrSell.setText("Sell");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jrBuy)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jrSell)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrSell, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jrBuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrBuyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrBuyActionPerformed

    @Override
    public void setData(Object o) {
        if (o.toString().equals("Buy")) {
            jrBuy.setSelected(true);
        } else {
            jrSell.setSelected(true);
        }
    }

    @Override
    public Object getData() {
        return jrBuy.isSelected() ? "Buy" : "Sell";
    }

    @Override
    public TableCustomCell createComponentCellEditor(TableCustom tc, TableRowData trd, Object o, int i, int i1) {
        CellTradeType cell = new CellTradeType();
        cell.setData(o);
        return cell;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup group;
    private javax.swing.JRadioButton jrBuy;
    private javax.swing.JRadioButton jrSell;
    // End of variables declaration//GEN-END:variables
}
