/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionariavehiculos;

/**
 *
 * @author matur
 */
public class Autos extends Vehiculo{
    private int cantidadPuerta;

    public Autos(int anio, double precioBase, boolean financiado, Marca marca, TipoCombustible tipoCombustible, int puertas) {
    super(anio, precioBase, financiado, marca, tipoCombustible);
    this.cantidadPuerta = cantidadPuerta;
        }
    
    @Override
    public double getPrecioFinal() {
        double precioFinal = getPrecioBase();
        
        if(isFinanciacion()){
            precioFinal *= 1.10;
        }
        
        return precioFinal;
    }

    
    
}
