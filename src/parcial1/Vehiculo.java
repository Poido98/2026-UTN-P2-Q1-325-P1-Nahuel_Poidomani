package parcial1;


public abstract class Vehiculo {
    protected String patente;
    protected String marca;
    protected int capacidadPasajeros;
    protected int anioFabricacion;

    public Vehiculo(String patente, String marca, int capacidadPasajeros, int anioFabricacion) {
        this.patente = patente;
        this.marca = marca;
        this.capacidadPasajeros = capacidadPasajeros;
        this.anioFabricacion = anioFabricacion;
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
        return this.patente.equalsIgnoreCase(otro.getPatente());
    }
    
    public abstract void realizarServicio();
    
    public abstract void mostrarDatos();
    
//    public void mostrarDatos() {
//        System.out.println("Colectivo " + ", Patente: " + patente + 
//                ", Marca: " + marca + ", Capacidad: " + capacidadPasajeros + 
//                ", Anio: " + anioFabricacion);
//    }
}
