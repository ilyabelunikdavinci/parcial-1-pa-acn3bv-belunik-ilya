import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Garaje {

    private String opcionElegida;
    private int totalprecio;
    private int capacidadMaxima;
    private int vehiculosActuales;
    private int cantidadVehiculos;
    
    public Garaje(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.vehiculosActuales = 0;
    }
    
    // Mostramos menú y devolvemos la opción elegida como número
    public int Menu() {
        System.out.println("\n=== MENU GARAJE ===");
        System.out.println("1. Auto");
        System.out.println("2. Moto");
        System.out.println("3. Camión");
        System.out.print("Seleccione el tipo de vehículo: ");
        Scanner sc = new Scanner(System.in);
        int opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer
        return opcion;
    }
    
    public Vehiculoprueba crearVehiculo(Scanner sc, int tipo) {
        if (vehiculosActuales >= capacidadMaxima) {
            System.out.println("No se puede agregar más vehículos. Capacidad máxima alcanzada.");
            return null;
        }
    
        System.out.print("Ingrese patente: ");
        String patente = sc.nextLine();

        System.out.print("Ingrese marca: ");
        String marca = sc.nextLine();

        System.out.print("Ingrese modelo: ");
        String modelo = sc.nextLine();

        int horas = 0;
        try {
            System.out.print("Ingrese horas de estadía: ");
            horas = sc.nextInt(); // Ahora se usa la variable externa
            sc.nextLine(); // Consumimos salto
            // ... crear vehículo, lógica...
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero válido.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        }

        Vehiculoprueba vehiculo = null;

        switch (tipo) {
            case 1: // Auto
                vehiculo = new Auto(patente, marca, modelo, horas);
                ((Auto) vehiculo).cobrarestadía();
                totalprecio = ((Auto) vehiculo).getPrecio();
                break;
            case 2: // Moto
                vehiculo = new Moto(patente, marca, modelo, horas);
                ((Moto) vehiculo).cobrarestadía();
                totalprecio = ((Moto) vehiculo).getPrecio();
                break;
            case 3: // Camión
                vehiculo = new Camion(patente, marca, modelo, horas);
                ((Camion) vehiculo).cobrarestadía();
                totalprecio = ((Camion) vehiculo).getPrecio();
                break;
        }
        
        cantidadVehiculos++;
        vehiculosActuales += vehiculo.getEspaciosOcupados();
        return vehiculo;
        
    }
    
    public int getPrecio() {
        return totalprecio; 
    }
    
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getVehiculosActuales() {
        return vehiculosActuales;
    }
    
    public void setVehiculosActuales(int cantidad) {
        this.vehiculosActuales = cantidad;
    }
    
    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }
    
    public void setCantidadVehiculos(int cantidad) {
        this.cantidadVehiculos = cantidad;
    }
    
}