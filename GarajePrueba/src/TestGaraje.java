import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class TestGaraje {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Garaje garaje = new Garaje(6);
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
                if (garaje.getVehiculosActuales() < garaje.getCapacidadMaxima()) {
                    int tipo = garaje.Menu(); // Pedimos tipo de vehículo
                    Vehiculoprueba v = garaje.crearVehiculo(sc, tipo);
                    if (v != null) {
                        listaVehiculos.add(v);
                        System.out.println("Vehículo registrado.");
                        System.out.println("Precio: $" + garaje.getPrecio());
                    }
                } else {
                    System.out.println("No hay espacio suficiente en el garaje.");
                }
                break;

                case 2:
                    System.out.print("Ingrese patente a retirar: ");
                    String patente = sc.nextLine();

                    boolean eliminado = false;

                    Iterator<Vehiculoprueba> iter = listaVehiculos.iterator();
                    while (iter.hasNext()) {
                        Vehiculoprueba vehiculo = iter.next();
                        if (vehiculo.getPatente().equalsIgnoreCase(patente)) {
                            iter.remove(); // Eliminar seguro del iterador
                            eliminado = true;
                            System.out.println("Vehículo retirado.");
                            garaje.setCantidadVehiculos(garaje.getCantidadVehiculos() - 1);
                            garaje.setVehiculosActuales(garaje.getVehiculosActuales() - vehiculo.getEspaciosOcupados());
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
                    System.out.println("Vehículos actuales: " + garaje.getCantidadVehiculos());
                    break;

                case 5: // Reportes
                    int totalVehiculos = listaVehiculos.size();
                    int autos = 0;
                    int motos = 0;
                    int camiones = 0;
                    int espaciosOcupados = 0;
                    int recaudacionTotal = 0;
                    
                    for (Vehiculoprueba vehiculo : listaVehiculos) {
                        espaciosOcupados += vehiculo.getEspaciosOcupados();
                        recaudacionTotal += vehiculo.getPrecio();
                        if (vehiculo instanceof Auto) {
                            autos++;
                        } else if (vehiculo instanceof Moto) {
                            motos++;
                        } else if (vehiculo instanceof Camion) {
                            camiones++;
                        }
                    }
                    
                    int capacidadMaxima = garaje.getCapacidadMaxima();
                    int espacioLibre = capacidadMaxima - espaciosOcupados;
                    
                    System.out.println("=== REPORTES ===");
                    System.out.println("Total vehículos: " + totalVehiculos);
                    System.out.println("Autos: " + autos);
                    System.out.println("Motos: " + motos);
                    System.out.println("Camiones: " + camiones);
                    System.out.println("Espacios ocupados: " + espaciosOcupados);
                    System.out.println("Espacios libres: " + espacioLibre);
                    System.out.println("Recaudación total: $" + recaudacionTotal);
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