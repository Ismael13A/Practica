package ec.edu.uce.ia.practica.infraestructure.persistence.repository;

import java.applet.AudioClip;

import ec.edu.uce.ia.practica.domain.model.Auditoria;
import ec.edu.uce.ia.practica.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImp implements AuditoriaRepository {
    @Inject
    EntityManager entityManager;
    @Override
    public void create(Auditoria auditoria) {
    this.entityManager.persist(auditoria);
    }

}
