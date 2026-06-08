//         CON LA VALIDACION CON ENUM

package parcial1;

public class LanchaTuristica extends Vehiculo{
    public enum TipoMotor {
        NAFTA,
        DIESEL,
        ELECTRICO;
    }
    
    private TipoMotor tipoMotor;

    public LanchaTuristica(String patente, String marca, int capacidad, int anio, TipoMotor tipoMotor) {
        super(patente, marca, capacidad, anio);
        this.tipoMotor = tipoMotor;
    }
    
    
    
    
//    public class LanchaTuristica extends Vehiculo{
//    private String tipoMotor;
//
//    public LanchaTuristica(String patente, String marca, int capacidad, int anio, String tipoMotor) {
//        super(patente, marca, capacidad, anio);
//        if (tipoMotor.equalsIgnoreCase("NAFTA") || tipoMotor.equalsIgnoreCase("DIESEL") || tipoMotor.equalsIgnoreCase("ELECTRICO")) {
//            this.tipoMotor = tipoMotor.toUpperCase();
//        } else {
//            System.out.println("Tipo de motor invalido, vuelva a elegir: ");
//        }
//    }
    
    
    
    
    
//    public LanchaTuristica(String patente, String marca, int capacidad, int anio, String tipoMotor) {
//        super(patente, marca, capacidad, anio);
//        this.tipoMotor = tipoMotor;
//    }
    
    
//Si quiero hacer la validacion solo en el contructor
//    -------------------------------------------------
//    public LanchaTuristica(String patente, String marca, int capacidad, int anio, String tipoMotor) {
//        super(patente, marca, capacidad, anio);
//        if (tipoMotor != null && (tipoMotor.equalsIgnoreCase("NAFTA") ||
//             tipoMotor.equalsIgnoreCase("DIESEL") ||
//             tipoMotor.equalsIgnoreCase("ELECTRICO"))) {
//            
//            this.tipoMotor = tipoMotor.toUpperCase();
//        } else {
//            System.out.println("Tipo de motor invalido, se asigna NAFTA por defecto.");
//            this.tipoMotor = "NAFTA";
//        }
//    }
    
    @Override
    public void realizarServicio() {
        System.out.println("La lancha turistica esta realizando una excursion con motor " + tipoMotor);
    }
    
//    @Override
//    public void mostrarDatos() {
//        super.mostrarDatos();
//        System.out.println("Lancha turistica, Tipo de motor: " + tipoMotor);
//    }
    
    @Override
    public void mostrarDatos() {
    System.out.println("Lancha Turistica - Patente: " + patente +
        ", Marca: " + marca + ", Capacidad: " + capacidadPasajeros +
        ", Anio: " + anioFabricacion + ", Motor: " + tipoMotor);
    }
    
}
