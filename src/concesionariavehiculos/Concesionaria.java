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
public class Concesionaria {
    private String nombre;
    private ArrayList<Cliente> clientes;
    private ArrayList<Vehiculo> vehiculosDisponibles;

    public Concesionaria(String nombre) {
        this.nombre = nombre;
        this.clientes = new ArrayList<>();;
        this.vehiculosDisponibles = new ArrayList<>();
    }
    
    public String getNombre(){
        return nombre;
    }
    
    
    public void mostrarNombre(){
        System.out.println("Nombre de la concesionaria: " + nombre);
    }

    
    public void agregarCliente(Cliente cliente){
        clientes.add(cliente);
    }
    public void agregarVehiculo(Vehiculo v){
        vehiculosDisponibles.add(v);
    }
    public Cliente buscarCliente(String dni){
        for (Cliente c : clientes){
            if (c.getDni().equals(dni)){
                return c;
            }
        }
        throw new ErrorBusqueda("No se encontro cliente con DNI: " + dni);
    }
    
    public Vehiculo buscarVehiculo(Marca marca, int año){
        for (Vehiculo v : vehiculosDisponibles){
            if(v.getMarca() == marca && v.getAño() == año){
                return v;
            }
        }
        throw new ErrorBusqueda("No se encontro vehículo " + marca + " año " + año);
    }
    
    public void registrarVenta(String dni, Marca marca, int año){
        Cliente cliente = buscarCliente(dni);
        if (cliente == null){
            System.out.println("No se encontro cliente con DNI: " + dni);
            return;
        }
        
        Vehiculo vehiculo = buscarVehiculo(marca, año);
        if (vehiculo == null){
            System.out.println("No se encontro vehiculo marca: " + marca + ", anio: " + año);
            return;
        }
        cliente.agregarVehiculo(vehiculo);
        vehiculosDisponibles.remove(vehiculo);
        
        mostrarResumenCompra(cliente, vehiculo);
    }
    
    public void mostrarGastos(){
        double totalGeneral = 0;
        
        System.out.println("------ LISTADO DE GASTOS POR CLIENTE -------");
        for (Cliente c : clientes){
            double totalCliente = c.totalGastado();
            totalGeneral += totalCliente;
            
            System.out.println("---------------");
            System.out.println("Cliente: " + c.getNombre() + " " + c.getApellido());
            System.out.println("DNI: " + c.getDni());
            System.out.println("Total gastado: $" + totalCliente);
        }
        
        System.out.println("------------------------------------");
        System.out.println("TOTAL GENERAL FACTURADO: $" + totalGeneral);
        
    }
    
    public double totalFacturado(){
         double totalGeneral = 0;

    for (Cliente c : clientes) {
        for (Vehiculo v : c.getVehiculosAdquiridos()) {
            totalGeneral += v.getPrecioFinal();
        }
    }

    System.out.println("--------------------------------------------");
    System.out.printf("TOTAL GENERAL FACTURADO: $%.2f%n", totalGeneral);
    System.out.println("--------------------------------------------");
    
    return totalGeneral;
    }
    
        private void mostrarResumenCompra(Cliente cliente, Vehiculo vehiculo) {
        System.out.println("--------------------------------------------");
        System.out.println("Nombre\tApellido\tDNI");
        System.out.println(cliente.getNombre() + "\t" + cliente.getApellido() + "\t" + cliente.getDni());
        System.out.println("--------------------------------------------");
        System.out.println("Marca\t\tAnio\tTipo Combustible");
        System.out.println(vehiculo.getMarca() + "\t" + vehiculo.getAño() + "\t" + vehiculo.getTipoCombustible());
        System.out.println("--------------------------------------------");
        System.out.println("Precio Base\tPrecio Final");
        System.out.println(vehiculo.getPrecioBase() + "\t" + vehiculo.getPrecioFinal());
        System.out.println("--------------------------------------------");
    }
    
}
