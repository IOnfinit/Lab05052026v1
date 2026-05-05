import java.util.ArrayList;

public class RegistroDisquera {

    private static RegistroDisquera Instance;
    private ArrayList<String> nomArtistas;

    private RegistroDisquera() {

        this.nomArtistas = new ArrayList();

    }

    public static RegistroDisquera getInstance() {

        if (Instance == null) {

            Instance = new RegistroDisquera();

        }

        return Instance;

    }

    public void registrarArtista(String nombre) {

        nomArtistas.add(nombre);

    }

    public void mostrarArtistas() {

        for (String nom : nomArtistas) {
            System.out.println(nom);
        }

    }



}
