package parcial1;

public class LanchaTuristica extends Vehiculo{
    private String tipoMotor;

    public LanchaTuristica(String patente, String marca, int capacidad, int anio, String tipoMotor) {
        super(patente, marca, capacidad, anio);
        if (tipoMotor.equalsIgnoreCase("NAFTA") || tipoMotor.equalsIgnoreCase("DIESEL") || tipoMotor.equalsIgnoreCase("ELECTRICO")) {
            this.tipoMotor = tipoMotor.toUpperCase();
        } else {
            System.out.print("Tipo de motor invalido, vuelva a elegir: ");
        }
    }
    
    @Override
    public void realizarServicio() {
        
        System.out.println("La lancha turistica esta realizando una excursion con motor " + tipoMotor);
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo de motor: " + tipoMotor);
    }
    
}
            

//        if (mision.equals("CARTOGRAFIA") || mision.equals("INVESTIGACION") || mision.equals("CONTACTO")) {
//            break;
//        } else {
//            System.out.print("Mision invalida, vuelva a elegir: ");
//                            }
//    }
    
    

