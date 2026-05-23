package parcial1;

public class ColectivoTuristico extends Vehiculo {
    private int cantidadPisos;

    public ColectivoTuristico(String patente, String marca, int capacidad, int anio, int pisos) {
        super(patente, marca, capacidad, anio);
        if (pisos == 1 || pisos == 2) {
            this.cantidadPisos = pisos;
        } else {
            System.out.println("Cantidad de pisos invalida, se asigna 1 por defecto ");
            this.cantidadPisos = 1;
        }
    }
    
    @Override
    public void realizarServicio() {
        System.out.println("El colectivo turistico esta realizando una excursion con " + cantidadPisos + " pisos");
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Cantidad de pisos: " + cantidadPisos);
    }
}

