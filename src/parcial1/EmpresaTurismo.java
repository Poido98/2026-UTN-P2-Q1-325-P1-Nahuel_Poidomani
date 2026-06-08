package parcial1;
import java.util.ArrayList;

public class EmpresaTurismo {
    private ArrayList<Vehiculo> flota = new ArrayList<>();
    
    public void agregarVehiculo(Vehiculo nuevo) {
        boolean duplicado = false;
        for (Vehiculo v : flota) {
            if (v.esIgual(nuevo)) {
                duplicado = true;
                System.out.println("Ya existe un vehiculo con esa patente");
                break;
            }
        }
        if (!duplicado) {
            flota.add(nuevo);
            System.out.println("Vehiculo agregado con exito");
        }
    }
    
    public void mostrarVehiculos() {
        for (int i = 0; i < flota.size(); i++) {
            flota.get(i).mostrarDatos();
            System.out.println("---------------");
        }
    }
    
    public void iniciarServicio() {
        for (int i = 0; i < flota.size(); i++) {
            flota.get(i).realizarServicio();
        }
    }
    
    
    public void buscarPorPatente(String patente) {
        boolean encontrado = false;
        for (Vehiculo v : flota) {
            if (v.getPatente().equalsIgnoreCase(patente)) {
                v.mostrarDatos();
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontro vehiculo con esa patente");
        }
    }
    
    //Muestra el de mayor capacidad
    public void mostrarCapacidadMayor(int valor) {
        boolean alguno = false;
        for (Vehiculo v : flota) {
            if (v.getCapacidadPasajeros() > valor) {
                v.mostrarDatos();
                System.out.println("------------");
                alguno = true;
            }
        }
        if (!alguno) {
            System.out.println("No hay vehiculos con capacidad mayor a " + valor);
        }
    }
    
    //Ordenar por año (descendente)
    public void ordenarPorAnio() {
        for (int i = 0; i < flota.size() - 1; i++) {
            for (int j = 0; j < flota.size() -i -1; j++) {
                Vehiculo v1 = flota.get(j);
                Vehiculo v2 = flota.get(j + 1);
                if (v1.getAnioFabricacion() < v2.getAnioFabricacion()) {
                    Vehiculo aux = v1;
                    flota.remove(j);
                    flota.add(j, v2);
                    flota.remove(j + 1);
                    flota.add(j + 1, aux);
                }
            }
        }
        mostrarVehiculos();
    }
    
    //Ordenar por capacidad (descendente)
    public void ordenarPorCapacidad() {
        for (int i = 0; i < flota.size() - 1; i++) {
            for (int j = 0; j < flota.size() -i -1; j++) {
                Vehiculo v1 = flota.get(j);
                Vehiculo v2 = flota.get(j + 1);
                if (v1.getCapacidadPasajeros() < v2.getCapacidadPasajeros()) {
                    Vehiculo aux = v1;
                    flota.remove(j);
                    flota.add(j, v2);
                    flota.remove(j + 1);
                    flota.add(j + 1, aux);
                }
            }
        }
        mostrarVehiculos();
    }
    

}
