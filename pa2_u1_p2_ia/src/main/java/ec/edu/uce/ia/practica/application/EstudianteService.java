package ec.edu.uce.ia.practica.application;

import java.util.Optional;

import ec.edu.uce.ia.practica.domain.model.Estudiante;
import ec.edu.uce.ia.practica.domain.repository.EstudianteRepository;
import ec.edu.uce.ia.practica.infraestructure.persistence.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {
    @Inject
    EstudianteRepository estudianteRepository;

    @MedirTiempo
    public void crear (Estudiante estudiante){
        this.estudianteRepository.create(estudiante);
    }
    @MedirTiempo
    public Optional <Estudiante> buscar (Integer id){
        return this.estudianteRepository.read(id);
    }
    @MedirTiempo
    public void actualizar (Estudiante estudainte){
        this.estudianteRepository.update(estudainte);
    }

    @MedirTiempo
    public void eliminar (Integer id){
        this.estudianteRepository.delete(id);
    }

}
