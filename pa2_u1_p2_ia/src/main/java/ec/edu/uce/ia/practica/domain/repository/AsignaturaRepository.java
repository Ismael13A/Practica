package ec.edu.uce.ia.practica.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.ia.practica.domain.model.Asignatura;

public interface AsignaturaRepository {

    public void create (Asignatura asignatura);
    public Optional<Asignatura> read (Integer id);
    public void update (Asignatura asignatura);
    public void  delete (Integer id);

    public List<Asignatura> readByNivel(String nivel);
    public List<Asignatura> readByNombre(String nombre);
    public Long countTotalAsignaturas();

}
