public abstract class Suscripcion {
    //Creamos una variable para que se pueda usar en las clases que se extienden
    protected String nombreUsuario;
    //Creamos el constructor y sus metodos
    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public abstract double calcularCuotaMensual();

    public void mostrarUsuario(){
        System.out.println("Usario: " + nombreUsuario);
    }
}
