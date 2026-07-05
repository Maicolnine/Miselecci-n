public class Jugador extends Persona {

    private String posicion;

    public Jugador(String nombre, int edad, String posicion) {
        super(nombre, edad);
        this.posicion = posicion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Posición: " + posicion);
        System.out.println("Acción: Está jugando el partido.");
    }
}