package ec.edu.uce.ia.practica.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.ia.practica.domain.model.Estudiante;
import ec.edu.uce.ia.practica.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class EstudianteRepositoyImp implements EstudianteRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
     this.entityManager.persist(estudiante); 
    }

    @Override
    public Optional<Estudiante> read(Integer id) {
      Estudiante estudiante = this.entityManager.find(Estudiante.class, id);
      return Optional.ofNullable(estudiante);
    }

    @Override
    public void update(Estudiante estudiante) {
    this.entityManager.merge(estudiante); 
    }

    @Override
    public void delete(Integer id) {
        Optional<Estudiante> estudiante = this.read(id);
       this.entityManager.remove(estudiante.get());
       estudiante.ifPresent(this.entityManager::remove);
    }

}
