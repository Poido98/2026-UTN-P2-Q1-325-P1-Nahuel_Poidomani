package parcial1;
import java.util.Scanner;
import parcial1.LanchaTuristica.TipoMotor;

public class Aplicacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmpresaTurismo empresa = new EmpresaTurismo();
        int opcion;
        //
        while (true) {
            System.out.println("=== MENU DE GESTION DE TRANSPORTE TURISTICO ===");
            System.out.println("1. Agregar vehiculo");
            System.out.println("2. Mostrar todos los vehiculos");
            System.out.println("3. Realizar servicios turisticos");
            System.out.println("4. Buscar vehiculo por patente");
            System.out.println("5. Mostrar vehiculos con capacidad mayor a un valor ingresado");
            System.out.println("6. Mostrar vehiculos ordenados por anio de fabricacion descendente");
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
                    
                    
                    String marca;
                    while (true) {
                        System.out.print("Marca: ");
                        marca = sc.nextLine().trim(); //elimina espacios en blanco
                        if (!marca.isEmpty()) {
                            break; //nombre valido -> sale del bucle
                        } else {
                            System.out.println("La marca no puede estar vacia");
                        }
                    }
                    
                    int capacidad;
                    while (true) {
                        System.out.print("Capacidad de pasajeros: ");
                        if (sc.hasNextInt()) {
                            capacidad = sc.nextInt();
                            sc.nextLine();
                            
                            if (capacidad > 0) {
                                break;
                            } else {
                                System.out.println("No puede ingresar una capacidad menor o igual a 0");
                            }
                        } else {
                            System.out.println("Entrada invalida, ingrese un numero");
                            sc.nextLine();
                        }
                    }
                    
                    int anio;
                    while (true) {
                        System.out.print("Anio de fabricacion: ");
                        if (sc.hasNextInt()) {
                            anio = sc.nextInt();
                            sc.nextLine();
                            
                            if (anio > 1989 && anio < 2027) {
                                break;
                            } else {
                                System.out.println("No puede ingresar anios menores a 1990 o mayores a 2026");
                            }
                        } else {
                            System.out.println("Entrada invalida, ingrese un numero");
                            sc.nextLine();
                        }
                    }
                    
                    Vehiculo nuevo = null;
                    
                    if (tipo == 1) {
                        int pisos;
                        while (true) {
                            System.out.print("Cantidad de pisos (1 o 2): ");
                            if (sc.hasNextInt()) {
                            pisos = sc.nextInt();
                            sc.nextLine();
                            
                                if (pisos == 1 || pisos == 2) {
                                    break;
                                } else {
                                System.out.println("Opcion invalida, ingrese 1 o 2");
                                }
                            } else {
                                System.out.println("Entrada invalida, ingrese un numero");
                                sc.nextLine();
                            }
                        }

                        nuevo = new ColectivoTuristico(patente, marca, capacidad, anio, pisos);

                    } else if (tipo == 2) {
                        System.out.print("Tiene aire acondicionado? (s/n): ");
                        String respuesta = sc.nextLine().trim();
                        boolean aire;

                        if (respuesta.equalsIgnoreCase("s") || respuesta.equalsIgnoreCase("si")) {
                            aire = true;
                        } else if (respuesta.equalsIgnoreCase("n") || respuesta.equalsIgnoreCase("no")) {
                            aire = false;
                        } else {
                            System.out.println("Entrada invalida, se asigna false por defecto.");
                            aire = false;
                        }
                        nuevo = new VanEjecutiva(patente, marca, capacidad, anio, aire);
                        
                    } else if (tipo == 3) {
                        TipoMotor motor = null;
                        while (true) {
                            System.out.print("Tipo de motor (NAFTA/DIESEL/ELECTRICO): ");
                            String entrada = sc.nextLine().trim().toUpperCase();
                            
                            if (entrada.equals("NAFTA")) {
                                motor = TipoMotor.NAFTA;
                                break;
                            } else if (entrada.equals("DIESEL")) {
                                motor = TipoMotor.DIESEL;
                                break;
                            } else if (entrada.equals("ELECTRICO")) {
                                motor = TipoMotor.ELECTRICO;
                                break;
                            } else {
                                System.out.println("Error, ingrese un tipo de motor valido");
                            }
                        }
                        
                        nuevo = new LanchaTuristica(patente, marca, capacidad, anio, motor);
                    }
                    
                    
                    
                    
//                    CON LA VALIDACION CLASICA COMO ESTABA (SIN ENUM)
                    
//                    else if (tipo == 3) {
//                        String motor;
//                        while (true) {
//                            System.out.print("Tipo de motor (NAFTA/DIESEL/ELECTRICO): ");
//                            motor = sc.nextLine().trim().toUpperCase();
//                            
//                            if (motor.equals("NAFTA") || motor.equals("DIESEL") || motor.equals("ELECTRICO")) {
//                                break;
//                            } else {
//                                System.out.println("Error, ingrese un tipo de motor valido");
//                            }
//                        }
//                        
//                        nuevo = new LanchaTuristica(patente, marca, capacidad, anio, motor);
//                    }
                    
                    
                    
                    
                    
//                    else if (tipo == 3) {
//                        System.out.print("Tipo de motor (NAFTA/DIESEL/ELECTRICO): ");
//                        String motor = sc.nextLine();
//                        nuevo = new LanchaTuristica(patente, marca, capacidad, anio, motor);
//                        empresa.agregarVehiculo(nuevo);
//                    }
                    
                    
                    if (nuevo != null) {
                        empresa.agregarVehiculo(nuevo);
                    }
                    break;
                    
                case 2:
                    empresa.mostrarVehiculos();
                    break;
                case 3:
                    empresa.iniciarServicio();
                    break;
                case 4:
                    System.out.print("Ingrese la patente a buscar: ");
                    String pat = sc.nextLine();
                    empresa.buscarPorPatente(pat);
                    break;
                case 5:
                    System.out.print("Ingrese un valor minimo de capacidad: ");
                    int val = sc.nextInt();
                    sc.nextLine();
                    empresa.mostrarCapacidadMayor(val);
                    break;
                case 6:
                    empresa.ordenarPorAnio();
                    break;
                case 7:
                    empresa.ordenarPorCapacidad();
                    break;
                case 8:
                    System.out.println("Saliendo...");
                    break;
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
