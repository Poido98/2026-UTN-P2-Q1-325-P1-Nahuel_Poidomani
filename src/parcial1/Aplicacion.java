package parcial1;
import java.util.Scanner;

public class Aplicacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmpresaTurismo empresa = new EmpresaTurismo();
        int opcion;
        
        while (true) {
            System.out.println("=== MENU DE GESTION DE TRANSPORTE TURISTICO ===");
            System.out.println("1. Agregar vehiculo");
            System.out.println("2. Mostrar todos los vehiculos");
            System.out.println("3. Realizar servicios turisticos");
            System.out.println("4. Buscar vehiculo por patente");
            System.out.println("5. Mostrar vehiculos con capacidad mayor a un valor ingresado");
            System.out.println("6. Mostrar vehiculos ordenados por año de fabricacion descendente");
            System.out.println("7. Mostrar vehiculos ordenados por capacidad de pasajeros descendente");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1:
                    int tipo;
                    while (true) {
                        System.out.println("--- Tipo de vehiculo ---");
                        System.out.println("1. Colectivo turistico");
                        System.out.println("2. Van ejecutiva");
                        System.out.println("3. Lancha turistica");
                        System.out.print("Seleccione tipo: ");

                        if (sc.hasNextInt()) {
                            tipo = sc.nextInt();
                            sc.nextLine(); //limpiar buffer
                            if (tipo >= 1 && tipo <= 3) {
                                break; //valido → sale del bucle
                            } else {
                                System.out.println("Opcion invalida, ingrese 1, 2 o 3.");
                            }
                        } else {
                            System.out.println("Entrada invalida, ingrese un numero.");
                            sc.nextLine(); //descarta entrada incorrecta
                        }
                    }
                    
                    String patente;
                    while (true) {
                        System.out.print("Patente: ");
                        patente = sc.nextLine().trim(); //elimina espacios en blanco
                        if (!patente.isEmpty()) {
                            break; //nombre valido -> sale del bucle
                        } else {
                            System.out.println("La patente no puede estar vacia");
                        }
                    }
                    System.out.print("Marca: ");
                    String marca;
                    
                    System.out.print("Capacidad de pasajeros: ");
                    
                    Vehiculo nuevo = null;
                    
                    if (tipo == 1) {
                        System.out.print("Colectivo turistico seleccionado");
                        String vehiculo;

                    } else if (tipo == 2) {
                        System.out.print("Van ejecutiva seccionada");
                        String vehiculo;
                        
                    } else if (tipo == 3) {
                        System.out.print("Lancha turistica seleccionada");
                        String vehiculo;
                    }
                case 2:
                    empresa.mostrarVehiculos();
                    break;
                case 3:
                    empresa.iniciarServicio();
                    break;
                case 4:
                    ;
                    ;
                    break;
                case 5:
                    ;
                    break;
                case 6:
                    empresa.ordenarPorAnio();
                    break;
                case 7:
                    empresa.ordenarPorCapacidad();
                    break;
                case 8:
                    System.out.println("Saliendo...");
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
            
            if (opcion == 8) {
                break;
            }
        }
        
        sc.close();
    }
}
