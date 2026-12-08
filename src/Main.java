public class Main{
static void main() {
    //Hacemos el main
    double suma = 0;
    Suscripcion [] suscripcion = {
        new SuscripcionFija("Ana",243.54),
        //new Suscripcion() {"x"},
        new SuscripcionPorUso("Juan",40,4.56)
    };
    for (Suscripcion s : suscripcion){
        s.mostrarUsuario();
        System.out.println("Cuota: "+ s.calcularCuotaMensual());
        suma += s.calcularCuotaMensual();
    }
    System.out.println("Suma: " + suma);
}
}
