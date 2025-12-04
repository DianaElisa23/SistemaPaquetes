import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final List<Cliente> clientes = new ArrayList<>();
    private static final List<Vehiculo> vehiculos = new ArrayList<>();
    private static final List<Paquete> paquetes = new ArrayList<>();
    private static int siguienteCodigoPaquete = 1000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        vehiculos.add(new Camion("Camion", 1000, "Diésel"));
        vehiculos.add(new Dron("Dron", 5, 10));

        while (true) {
            System.out.println("\nMenú");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Crear paquete");
            System.out.println("3. Registrar vehículo");
            System.out.println("4. Asignar paquete a vehículo");
            System.out.println("5. Detalles vehículos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine().trim();
            int opcion;
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingrese un número entre 0 y 6.");
                continue;
            }

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo...");
                    sc.close();
                    return;
                case 1:
                    registrarCliente(sc);
                    break;
                case 2:
                    crearPaquete(sc);
                    break;
                case 3:
                    registrarVehiculo(sc);
                    break;
                case 4:
                    asignarPaquete(sc);
                    break;
                case 5:
                    detallesVehiculos();
                    break;
                default:
                    System.out.println("Opción incorrecta ingrese uno del menu");
            }
        }
    }

    private static void registrarCliente(Scanner sc) {
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Ingrese teléfono de contacto: ");
        String telefono = sc.nextLine();

        Cliente c = new Cliente(nombre, direccion, telefonoContacto);
        clientes.add(c);
        System.out.println("Cliente registrado: " + nombre);
    }

    private static void crearPaquete(Scanner sc) {
        int codigo = siguienteCodigoPaquete++;
        System.out.println("Código de seguimiento asignado: " + codigo);

        System.out.print("Ingrese peso en kg (entero): ");
        String sPeso = sc.nextLine();
        int peso;

        System.out.print("Ingrese dimensión (ej: 30x20x10): ");
        String dim = sc.nextLine();

        System.out.print("Estado inicial (ej: Pendiente/En tránsito/Entregado)");
        String estado = sc.nextLine().trim();
        if (estado.isEmpty()) estado = "Pendiente";

        Paquete p = new Paquete(codigo, peso, dimemsion, estado);
        paquetes.add(p);
        System.out.println("Paquete creado: " + codigo + " peso:" + peso + "kg, estado:" + estado);
    }

}