package banco;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {

    private Cliente cl;
    private Cuenta[] misCuentas;
    private int intentos = 0;


    public Login(Cliente cliente) {
        initComponents();
        this.cl = cliente;
        this.misCuentas = cliente.obtenerCuentas();
        for (int x = 0; x < misCuentas.length; x++) {
            String numeroCta = String.valueOf(misCuentas[x].getNumero());
            cboCuentas.addItem(numeroCta);
        }
        lblRut.setText("Rut: " + cliente.getRut());
        lblNombre.setText("Nombre: " + cliente.getNombre() + " " + cliente.getApellido());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        lblCuentas = new javax.swing.JLabel();
        cboCuentas = new javax.swing.JComboBox<>();
        btnCajero = new javax.swing.JButton();
        lblRut = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblNombre.setText(".");

        lblCuentas.setText("Cuentas");

        cboCuentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCuentasActionPerformed(evt);
            }
        });

        btnCajero.setText("Ir al cajero automático");
        btnCajero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCajeroActionPerformed(evt);
            }
        });

        lblRut.setText(".");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCuentas)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnCajero, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
                                    .addComponent(cboCuentas, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addComponent(lblRut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(lblRut)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCuentas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboCuentas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnCajero)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCajeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCajeroActionPerformed
        Cliente clienteAux = null;

        Cuenta ctaSel = null;
        int clave = 0;
        int ctaSeleccionada = Integer.parseInt(cboCuentas.getSelectedItem().toString());
        for (int x = 0; x < misCuentas.length; x++) {
            if (misCuentas[x].getNumero() == ctaSeleccionada) {
                ctaSel = misCuentas[x];
            }
        }
        do {
            int claveIngresada = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese clave", "Clave", JOptionPane.INFORMATION_MESSAGE));
            if (claveIngresada == ctaSel.getClave()) {
                intentos = 5;
                CajeroAutomatico cajero = new CajeroAutomatico("Nombre: " + cl.getNombre(), ctaSel);
                cajero.setLocationRelativeTo(null);
                cajero.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Clave incorrecta", "Login", JOptionPane.ERROR_MESSAGE);
                intentos = intentos + 1;
            }
        } while (intentos < 3);
    }//GEN-LAST:event_btnCajeroActionPerformed

    private void cboCuentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCuentasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboCuentasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCajero;
    private javax.swing.JComboBox<String> cboCuentas;
    private javax.swing.JLabel lblCuentas;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRut;
    // End of variables declaration//GEN-END:variables
}
