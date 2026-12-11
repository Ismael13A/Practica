package ec.edu.uce.ia.practica.infraestructure.persistence.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.ia.practica.domain.model.Auditoria;
import ec.edu.uce.ia.practica.infraestructure.persistence.repository.AuditoriaRepositoryImp;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInter {

    @Inject
    private AuditoriaRepositoryImp auditoriaRepositoryImp;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
       long tiempoInicio = System.currentTimeMillis();
       Object result =context.proceed();
       long tiempoFin = System.currentTimeMillis();
       System.out.println("Tiempo de ejecución del método " + context.getMethod().getName() + ": " + (tiempoFin - tiempoInicio) + " ms");
       Auditoria auditoria = new Auditoria();
       auditoria.setNombreMetodo(context.getMethod().getName());
       auditoria.setFechaEjecucion(LocalDateTime.now());
       auditoria.setTiempoEjecucion(tiempoFin - tiempoInicio);
       auditoriaRepositoryImp.create(auditoria);
       
        return result;
        }

}
