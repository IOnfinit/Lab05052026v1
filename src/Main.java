public class Main {
    public static void main (String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("TheWeeknd");
        departamentoMarketing.registrarArtista("Dualipa");
        departamentoProduccion.registrarArtista("Rosalia");

        departamentoMarketing.mostrarArtistas();

        //Comparar, debe retornar true
        System.out.println(departamentoMarketing == departamentoProduccion);


    }
}
