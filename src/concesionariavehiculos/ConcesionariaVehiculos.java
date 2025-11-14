/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concesionariavehiculos;

/**
 *
 * @author matur
 */
public class ConcesionariaVehiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Concesionaria concesionaria = new Concesionaria("AutosUTN");
        concesionaria.mostrarNombre(); 

        
        Cliente c1 = new Cliente("Hector", "Rojas", "7254798");
        Cliente c2 = new Cliente("Ana", "Lopez", "12345678");

        concesionaria.agregarCliente(c1);
        concesionaria.agregarCliente(c2);

        
        Vehiculo auto1 = new Autos(2022, 600000, true, Marca.CHEVROLET, TipoCombustible.DIESEL, 4);
        Vehiculo auto2 = new Autos(2023, 950000, false, Marca.FORD, TipoCombustible.NAFTA, 5);
        Vehiculo moto1 = new Motos(true, 2024, 750000, true, Marca.QR_MOTOR, TipoCombustible.GAS_NATURAL);
        Vehiculo moto2 = new Motos(false, 2023, 400000, false, Marca.HONDA, TipoCombustible.NAFTA);

        concesionaria.agregarVehiculo(auto1);
        concesionaria.agregarVehiculo(auto2);
        concesionaria.agregarVehiculo(moto1);
        concesionaria.agregarVehiculo(moto2);

        System.out.println("\n=== REGISTRAR VENTAS ===\n");

       
        try {
            concesionaria.registrarVenta("7254798", Marca.QR_MOTOR, 2024); 
        } catch (ErrorBusqueda e) {
            System.out.println(e.getMessage());
        }

        try {
            concesionaria.registrarVenta("99999999", Marca.HONDA, 2023); 
        } catch (ErrorBusqueda e) {
            System.out.println(e.getMessage());
        }

        try {
            concesionaria.registrarVenta("12345678", Marca.CHEVROLET, 2022);
        } catch (ErrorBusqueda e) {
            System.out.println(e.getMessage());
        }

        
        System.out.println("\n=== GASTOS POR CLIENTE ===");
        concesionaria.mostrarGastos();

        System.out.println("\n=== TOTAL FACTURADO POR CONCESIONARIA ===");
        concesionaria.totalFacturado();
    }
    }
    

