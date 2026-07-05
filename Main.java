public class Main {

        public static void main(String[] args) {

                Jugador jugador = new Jugador("Luis Díaz", 28, "Delantero");

                DirectorTecnico entrenador = new DirectorTecnico("Néstor Lorenzo", 59, 20);

                PreparadorFisico preparador = new PreparadorFisico("Carlos Pérez", 40, "Resistencia");

                Utilero utilero = new Utilero("Miguel Torres", 35, "Uniformes");

                System.out.println("===== JUGADOR =====");
                jugador.mostrarInformacion();

                System.out.println();

                System.out.println("===== DIRECTOR TÉCNICO =====");
                entrenador.mostrarInformacion();

                System.out.println();

                System.out.println("===== PREPARADOR FÍSICO =====");
                preparador.mostrarInformacion();

                System.out.println();

                System.out.println("===== UTILERO =====");
                utilero.mostrarInformacion();
        }
}