
package banco;

import javax.swing.JOptionPane;

public class Cuenta {
    private int numero, saldo, clave;
    private int tipo; //0 = cte, 1 = vista, 2 = ahorro
    private String banco, estado;
    
    public boolean abono(int dinero){
        if(dinero > 0){
            saldo = saldo + dinero;
            JOptionPane.showMessageDialog(null, "Deposito realizado con exito");
            return true;
        }else
            JOptionPane.showMessageDialog(null, "Deposito no realizado");
            return false;
    }
    
    public boolean cargo(int dinero){
        if(saldo >= dinero && dinero > 0){
            saldo = saldo - dinero;
            JOptionPane.showMessageDialog(null, "Giro realizado con exito");
            return true;
        }else
            JOptionPane.showMessageDialog(null, "Giro no realizado");
            return false;
    }

    public Cuenta(String banco, int numero, int tipo) {
        estado = "Activa";
        this.banco = banco;
        this.numero = numero;
        this.tipo = tipo;
    }
    
    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }
    
    public String getBanco(){
        return banco;
    }
    
    public int getNumero() {
        return numero;
    }

    public int getTipo() {
        return tipo;
    }

    public int getSaldo() {
        return saldo;
    }

    public int getClave() {
        return clave;
    }    
}
