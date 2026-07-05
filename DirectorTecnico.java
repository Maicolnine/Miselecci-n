public class DirectorTecnico extends Persona {

    private int experiencia;

    public DirectorTecnico(String nombre, int edad, int experiencia) {
        super(nombre, edad);
        this.experiencia = experiencia;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Años de experiencia: " + experiencia);
        System.out.println("Acción: Está dirigiendo el equipo.");
    }
}