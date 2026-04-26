package pe.edu.upeu.repository;

import pe.edu.upeu.model.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {
    private List<Estudiante> lista = new ArrayList<>();

    public void agregar(Estudiante e) { lista.add(e); }
    public List<Estudiante> obtenerTodos() { return lista; }
}
