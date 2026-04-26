package pe.edu.upeu.service;

import pe.edu.upeu.model.Estudiante;
import pe.edu.upeu.repository.EstudianteRepository;
import java.util.List;

public class EstudianteService {
    private EstudianteRepository repo = new EstudianteRepository();

    public void guardarEstudiante(Estudiante e) {
        repo.agregar(e);
    }

    public List<Estudiante> listarEstudiantes() {
        return repo.obtenerTodos();
    }
}