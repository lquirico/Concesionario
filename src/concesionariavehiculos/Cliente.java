/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionariavehiculos;

import java.util.ArrayList;

/**
 *
 * @author matur
 */
public class Cliente {
    private String nombre;
    private String apellido;
    private String Dni;
    private ArrayList<Vehiculo> vehiculosAdquiridos;

    public Cliente(String nombre, String apellido, String Dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.Dni = Dni;
        this.vehiculosAdquiridos = new ArrayList<>();
    }
    
    public void agregarVehiculo(Vehiculo vehiculo){
        vehiculosAdquiridos.add(vehiculo);
    }
    
    public double totalGastado(){
        double total = 0;
        for (Vehiculo v : vehiculosAdquiridos){
            total += v.getPrecioFinal();
        }
        return total;
    }

    public String getDni() {
        return Dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public ArrayList<Vehiculo> getVehiculosAdquiridos() {
        return vehiculosAdquiridos;
    }

    

  
    
    
}
