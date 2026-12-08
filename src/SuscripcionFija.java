//Clase que extiende de suscripcion
public class SuscripcionFija extends Suscripcion{
    //Creamos la variable y su constructor
    private double cuotaMensual;

    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        this.cuotaMensual = cuotaMensual;
    }
    //Sobreescribimos el metodo
    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}
