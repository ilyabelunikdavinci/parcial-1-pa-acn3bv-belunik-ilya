import java.util.ArrayList;
import java.util.Scanner;

public class TestGaraje {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Garaje garaje = new Garaje(10);
        ArrayList<Vehiculoprueba> listaVehiculos = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GARAJE ===");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar salida");
            System.out.println("3. Listar vehículos");
            System.out.println("4. Estado del garaje");
            System.out.println("5. Reportes");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiamos buffer

            switch (opcion) {

                case 1:
                    int tipo = garaje.Menu(); // Pedimos tipo de vehículo
                    Vehiculoprueba v = garaje.crearVehiculo(sc, tipo);
                    if (v != null) {
                        listaVehiculos.add(v);
                        System.out.println("Vehículo registrado.");
                        System.out.println("Precio: $" + garaje.getPrecio());
                    }
                    break;

                case 2:
                    System.out.print("Ingrese patente a retirar: ");
                    String patente = sc.nextLine();

                    boolean eliminado = false;

                    for (Vehiculoprueba vehiculo : listaVehiculos) {
                        if (vehiculo.getPatente().equalsIgnoreCase(patente)) {
                            listaVehiculos.remove(vehiculo);
                            eliminado = true;
                            System.out.println("Vehículo retirado.");
                            garaje.setVehiculosActuales(garaje.getVehiculosActuales() - 1);
                            break;
                        }
                    }

                    if (!eliminado) {
                        System.out.println("Vehículo no encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("\n=== LISTA DE VEHÍCULOS ===");

                    if (listaVehiculos.isEmpty()) {
                        System.out.println("No hay vehículos.");
                    } else {
                        for (Vehiculoprueba vehiculo : listaVehiculos) {
                            System.out.println(vehiculo);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Capacidad máxima: " + garaje.getCapacidadMaxima());
                    System.out.println("Vehículos actuales: " + garaje.getVehiculosActuales());
                    break;

                case 5:
                    System.out.println("=== REPORTES ===");
                    System.out.println("Total vehículos: " + listaVehiculos.size());
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 6);

        sc.close();
    }
}