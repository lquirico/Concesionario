/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionariavehiculos;

/**
 *
 * @author matur
 */
public class ErrorBusqueda extends RuntimeException{
    public ErrorBusqueda(String mensaje) {
        super(mensaje);
    }
}