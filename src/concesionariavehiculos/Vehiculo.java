/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionariavehiculos;

/**
 *
 * @author matur
 */
public abstract class Vehiculo {
    private int año;
    private double precioBase;
    private boolean financiacion;
    private Marca marca;
    private TipoCombustible tipoCombustible;

    public Vehiculo(int año, double precioBase, boolean financiacion, Marca marca, TipoCombustible tipoCombustible) {
        this.año = año;
        this.precioBase = precioBase;
        this.financiacion = financiacion;
        this.marca = marca;
        this.tipoCombustible = tipoCombustible;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public boolean isFinanciacion() {
        return financiacion;
    }

    public Marca getMarca() {
        return marca;
    }

    public int getAño() {
        return año;
    }

    public TipoCombustible getTipoCombustible() {
        return tipoCombustible;
    }
    
        
    
    public abstract double getPrecioFinal();

}
