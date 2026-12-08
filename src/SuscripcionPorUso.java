//Clase que extiende de suscripcion
public class SuscripcionPorUso extends Suscripcion{
    //Creamos las variables, el constructor y los getters y los setters
    private int gigasConsumidos;
    private double precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, int gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = precioPorGiga;
    }

    public void setGigasConsumidos(int gigasConsumidos) {
        if (gigasConsumidos<0){
            throw new IllegalArgumentException("Los gigas no pueden ser negativos");
        }
        this.gigasConsumidos = gigasConsumidos;
    }

    public void setPrecioPorGiga(double precioPorGiga) {
        if (precioPorGiga<0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precioPorGiga = precioPorGiga;
    }
    //Sobreescribimos el metodo
    @Override
    public double calcularCuotaMensual() {
        double cuotaMensual;
        cuotaMensual = (precioPorGiga*gigasConsumidos);
        return cuotaMensual;
    }
}
