package banco;

import javax.swing.JOptionPane;

public class GestionCuentas extends javax.swing.JFrame {

    private Cliente cli;
    private Cuenta cta;
    private Cuenta[] misCuentas;

    private int select;

    public GestionCuentas(Cliente cli) {
        initComponents();
        this.cli = cli;
        lblNombre.setText(cli.getNombre() + " " + cli.getApellido());
        lblRut.setText(cli.getRut());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpTipoCuenta = new javax.swing.ButtonGroup();
        jTextField2 = new javax.swing.JTextField();
        optUno = new javax.swing.JRadioButton();
        optDos = new javax.swing.JRadioButton();
        optTres = new javax.swing.JRadioButton();
        btnAgregarCta = new javax.swing.JButton();
        btnEliminarCta = new javax.swing.JButton();
        lblRut = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNroCta = new javax.swing.JTextField();
        txtBanco = new javax.swing.JTextField();
        lblNroCta = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        jTextField2.setText("jTextField2");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        grpTipoCuenta.add(optUno);
        optUno.setText("Cta Corriente");
        optUno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optUnoActionPerformed(evt);
            }
        });

        grpTipoCuenta.add(optDos);
        optDos.setText("Cta Vista");

        grpTipoCuenta.add(optTres);
        optTres.setText("Cta Ahorro");

        btnAgregarCta.setText("Agregar Cuenta");
        btnAgregarCta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarCtaActionPerformed(evt);
            }
        });

        btnEliminarCta.setText("Eliminar Cuenta");
        btnEliminarCta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarCtaActionPerformed(evt);
            }
        });

        lblRut.setText("Rut ");

        lblNombre.setText("Nombre");

        txtNroCta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNroCtaActionPerformed(evt);
            }
        });

        txtBanco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBancoActionPerformed(evt);
            }
        });

        lblNroCta.setText("N° de cuenta");

        jLabel1.setText("Banco");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtBanco, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNroCta, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(77, 77, 77)
                            .addComponent(btnAgregarCta, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(btnEliminarCta, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(17, 17, 17)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNroCta)
                                .addComponent(optTres)
                                .addComponent(optDos)
                                .addComponent(optUno, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1)))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(20, 20, 20)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblRut, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(72, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblRut)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNombre)
                .addGap(18, 18, 18)
                .addComponent(lblNroCta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNroCta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBanco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                .addComponent(optUno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(optDos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(optTres)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarCta)
                    .addComponent(btnEliminarCta))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void optUnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optUnoActionPerformed

    }//GEN-LAST:event_optUnoActionPerformed

    private void txtBancoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBancoActionPerformed

    }//GEN-LAST:event_txtBancoActionPerformed

    private void txtNroCtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNroCtaActionPerformed

    }//GEN-LAST:event_txtNroCtaActionPerformed

    private void btnAgregarCtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarCtaActionPerformed
        if (optUno.isSelected()) {
            select = 0;
        }
        if (optDos.isSelected()) {
            select = 1;
        }
        if (optTres.isSelected()) {
            select = 2;
        }

        cli.agregarCuenta(new Cuenta (txtBanco.getText(), Integer.parseInt(txtNroCta.getText()), select));
        JOptionPane.showMessageDialog(null, "Cuenta agregada al cliente " + lblNombre.getText());
    }//GEN-LAST:event_btnAgregarCtaActionPerformed

    private void btnEliminarCtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarCtaActionPerformed
        if (optUno.isSelected()) {
            select = 0;
        }
        if (optDos.isSelected()) {
            select = 1;
        }
        if (optTres.isSelected()) {
            select = 2;
        }
        
        
        cli.eliminarCuenta(Integer.parseInt(txtNroCta.getText()));
//        Cuenta cu = new Cuenta(txtBanco.getText(), Integer.parseInt(txtNroCta.getText()), select);
//        misCuentas.remove(cu);
        JOptionPane.showMessageDialog(null, "Cuenta eliminada ");
    }//GEN-LAST:event_btnEliminarCtaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarCta;
    private javax.swing.JButton btnEliminarCta;
    private javax.swing.ButtonGroup grpTipoCuenta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNroCta;
    private javax.swing.JLabel lblRut;
    private javax.swing.JRadioButton optDos;
    private javax.swing.JRadioButton optTres;
    private javax.swing.JRadioButton optUno;
    private javax.swing.JTextField txtBanco;
    private javax.swing.JTextField txtNroCta;
    // End of variables declaration//GEN-END:variables
}
