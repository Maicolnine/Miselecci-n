public class Utilero extends Persona {

    private String material;

    public Utilero(String nombre, int edad, String material) {
        super(nombre, edad);
        this.material = material;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Material que organiza: " + material);
        System.out.println("Acción: Está organizando los implementos.");
    }
}