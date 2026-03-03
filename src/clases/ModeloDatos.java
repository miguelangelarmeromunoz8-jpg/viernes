package clases;

import java.util.ArrayList;
import entidades.Estudiante;

public class ModeloDatos {

    private ArrayList<Estudiante> listaEstudiantes;

    public ModeloDatos() {
        listaEstudiantes = new ArrayList<>();
    }

    public void registrarEstudiante(Estudiante est) {
        listaEstudiantes.add(est);
    }

    public ArrayList<Estudiante> getListaEstudiantes() {
        return listaEstudiantes;
    }
}