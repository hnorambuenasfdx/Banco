
package banco;

import java.util.ArrayList;


public class Cliente {
    private String rut, nombre, apellido;
    private ArrayList<Cuenta> misCuentas = new ArrayList<>();
    
    public Cuenta[] obtenerCuentas(){
        Cuenta[] arregloCuentas = new Cuenta[misCuentas.size()];
        for (int x = 0; x < misCuentas.size(); x++) {
            arregloCuentas[x] = misCuentas.get(x);  
        }
        
        return arregloCuentas;
    }
    
    public boolean agregarCuenta(Cuenta c){
        c.setClave(1234);
        misCuentas.add(c);
        return true;
    }
    
    public void eliminarCuenta(int numero){
        for (int x = 0; x < misCuentas.size(); x++){
            if(misCuentas.get(x).getNumero() == numero){
                misCuentas.remove(x);       
            }
        }
    }
    
    public Cliente(String rut, String nombre, String apellido) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    } 
    
}
