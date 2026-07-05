public class PreparadorFisico extends Persona {

    private String especialidad;

    public PreparadorFisico(String nombre, int edad, String especialidad) {
        super(nombre, edad);
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Acción: Está preparando los entrenamientos.");
    }
}