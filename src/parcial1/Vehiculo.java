package parcial1;
import java.util.Scanner;

public abstract class Vehiculo {
    String patente;
    private String marca;
    private int capacidadPasajeros;
    private int anioFabricacion;

    public Vehiculo(String patente, String marca, int capacidad, int anio) {
        this.patente = patente;
        this.marca = marca;
        this.capacidadPasajeros = capacidad;
        this.anioFabricacion = anio;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }
    
    public boolean esIgual(Vehiculo otro) {
        return this.patente.equalsIgnoreCase(otro.patente);
    }
    
    public abstract void realizarServicio();
    
    public void mostrarDatos() {
        System.out.println("Colectivo " + ", Patente: " + patente + 
                ", Marca: " + marca + ", Capacidad: " + capacidadPasajeros + 
                ", Año: " + anioFabricacion);
    }
    
    
}
