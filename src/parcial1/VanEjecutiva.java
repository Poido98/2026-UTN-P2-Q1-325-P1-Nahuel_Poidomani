package parcial1;

public class VanEjecutiva extends Vehiculo {
    private boolean aireAcondicionado;

    public VanEjecutiva(String patente, String marca, int capacidad, int anio, boolean aireAconcidionado) {
        super(patente, marca, capacidad, anio);
        this.aireAcondicionado = aireAcondicionado;
    }
    
    @Override
    public void realizarServicio() {
        System.out.println("La van ejecutiva esta realizando una excursion con " + (aireAcondicionado ? "con aire acondicionado." : "sin aire"));
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Aire acondicionado: " + aireAcondicionado);
    }
}
