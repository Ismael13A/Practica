package ec.edu.uce.ia.practica.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.ia.practica.domain.model.Asignatura;
import ec.edu.uce.ia.practica.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class AsignaturaRepositoryImp implements AsignaturaRepository {

    @Inject
    private EntityManager entityManager;


    @Override
    public void create(Asignatura asignatura) {
        this.entityManager.persist(asignatura);
    }

    @Override
    public void delete(Integer id) {
        Optional <Asignatura> asignatura = this.read(id);
        this.entityManager.remove(asignatura);
        asignatura.ifPresent(this.entityManager::remove);
    }
    @Override
    public Optional<Asignatura> read(Integer id) {
        Asignatura asignatura = this.entityManager.find(Asignatura.class, id);
        return Optional.ofNullable(asignatura);

    }
    @Override
    public void update(Asignatura asignatura) { 
        this.entityManager.merge(asignatura);
    }

    @Override
    public List<Asignatura> readByNivel(String nivel) {
        TypedQuery<Asignatura> query = this.entityManager.createNamedQuery("Asignatura.buscarPorNivel", Asignatura.class);
        query.setParameter("nivel", nivel);
        return query.getResultList();   
    }

    @Override
    public List<Asignatura> readByNombre(String nombre) {
        TypedQuery<Asignatura> query = this.entityManager.createNamedQuery("Asignatura.buscarPorNombre", Asignatura.class);
        query.setParameter("nombre", nombre);
        return query.getResultList();
    }   

    @Override
    public Long countTotalAsignaturas() {
        TypedQuery<Long> query = this.entityManager.createNamedQuery("Asignatura.contarTotalAsignaturas",Long.class);
            return query.getSingleResult();
    }



}
