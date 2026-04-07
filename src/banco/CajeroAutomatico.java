package banco;

import javax.swing.JOptionPane;

public class CajeroAutomatico extends javax.swing.JFrame {

    private String nombreCliente;
    private Cuenta cta;

    public CajeroAutomatico(String nombreCliente, Cuenta cta) {
        initComponents();
        this.nombreCliente = nombreCliente;
        this.cta = cta;
        lblNombre.setText(nombreCliente);
        lblBanco.setText("Banco " + cta.getBanco() + ", cuenta n°: " + cta.getNumero());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        lblBanco = new javax.swing.JLabel();
        btnSaldo = new javax.swing.JButton();
        btnGiro = new javax.swing.JButton();
        btnDeposito = new javax.swing.JButton();
        btnClave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblNombre.setText("Nombre");

        lblBanco.setText("Banco");

        btnSaldo.setText("Consulta de saldo");
        btnSaldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaldoActionPerformed(evt);
            }
        });

        btnGiro.setText("Giro");
        btnGiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGiroActionPerformed(evt);
            }
        });

        btnDeposito.setText("Deposito");
        btnDeposito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepositoActionPerformed(evt);
            }
        });

        btnClave.setText("Cambiar clave");
        btnClave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblNombre)
                        .addComponent(btnClave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDeposito, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGiro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                    .addComponent(lblBanco))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombre)
                .addGap(18, 18, 18)
                .addComponent(lblBanco)
                .addGap(57, 57, 57)
                .addComponent(btnSaldo)
                .addGap(18, 18, 18)
                .addComponent(btnGiro)
                .addGap(18, 18, 18)
                .addComponent(btnDeposito)
                .addGap(18, 18, 18)
                .addComponent(btnClave)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaldoActionPerformed
        JOptionPane.showMessageDialog(null, "Su saldo es: " + cta.getSaldo(), "Consulta de saldo", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnSaldoActionPerformed

    private void btnGiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGiroActionPerformed
        String giro = JOptionPane.showInputDialog("Ingrese cantidad a girar:");
        cta.cargo(Integer.parseInt(giro));
    }//GEN-LAST:event_btnGiroActionPerformed

    private void btnDepositoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepositoActionPerformed
        String deposito = JOptionPane.showInputDialog("Ingrese cantidad a depositar:");
        cta.abono(Integer.parseInt(deposito));
    }//GEN-LAST:event_btnDepositoActionPerformed

    private void btnClaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClaveActionPerformed
        String claveActual = JOptionPane.showInputDialog("Ingrese clave actual:");
        if (claveActual.equals(String.valueOf(cta.getClave()))) {
            String clave1 = JOptionPane.showInputDialog("Ingrese nueva clave:");
            String clave2 = JOptionPane.showInputDialog("Reingrese nueva clave:");
            if (clave2.equals(clave1)) {
                cta.setClave(Integer.parseInt(clave2));
                JOptionPane.showMessageDialog(null, "Su clave se cambió con éxito");
            } else {
                JOptionPane.showMessageDialog(null, "Las claves ingresadas no son iguales", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Las claves ingresadas no es correcta", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnClaveActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClave;
    private javax.swing.JButton btnDeposito;
    private javax.swing.JButton btnGiro;
    private javax.swing.JButton btnSaldo;
    private javax.swing.JLabel lblBanco;
    private javax.swing.JLabel lblNombre;
    // End of variables declaration//GEN-END:variables
}
