/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionariavehiculos;

/**
 *
 * @author matur
 */
public class Motos extends Vehiculo{
    private boolean cascoIncluido;
    private static final double COSTO_CASCO = 15000;

    public Motos(boolean cascoIncluido, int año, double precioBase, boolean financiacion, Marca marca, TipoCombustible tipoCombustible) {
        super(año, precioBase, financiacion, marca, tipoCombustible);
        this.cascoIncluido = cascoIncluido;
    }

    

    public boolean isCascoIncluido() {
        return cascoIncluido;
    }
    
    

    @Override
    public double getPrecioFinal() {
        double precioFinal = getPrecioBase();
        
        if(isFinanciacion()){
            precioFinal *= 1.10;
        }
        if(isCascoIncluido()){
            precioFinal += COSTO_CASCO;
        }
        return precioFinal;
    }


    
}
