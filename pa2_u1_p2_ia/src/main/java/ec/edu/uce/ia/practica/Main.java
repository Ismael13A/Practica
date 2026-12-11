package ec.edu.uce.ia.practica;

import java.time.LocalDateTime;

import org.hibernate.internal.util.Optional;

import java.util.List;
import ec.edu.uce.ia.practica.application.AsignaturaService;
import ec.edu.uce.ia.practica.application.EstudianteService;
import ec.edu.uce.ia.practica.domain.model.Asignatura;
import ec.edu.uce.ia.practica.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private AsignaturaService asignaturaService;
    @Inject
    private EstudianteService estudianteService;

    public static void main(String [] args){

        Quarkus.run(Main.class, args);

    }

    @Override
    public int run(String... args) throws Exception {
        
        Asignatura asignatura= new Asignatura();
        asignatura.setCodigo("001");
        asignatura.setNombre("Porgarmacion");
        asignatura.setNivel("Segundo");
        asignatura.setNumeroCreditos(10);
        asignatura.setFechaCreacion(LocalDateTime.now());
        
        asignaturaService.guardar(asignatura);
        asignatura.setNombre("Porgra Avanzada");
        asignaturaService.actualizar(asignatura);
        System.out.println(asignatura.toString());

        List<Asignatura> asignaturaByNivel = this.asignaturaService.buscarPorNivel("Segundo");
        asignaturaByNivel.forEach(System.out ::println);

        List<Asignatura> asignaturaByName = this.asignaturaService.buscarPorNombre("Porgra");
        asignaturaByName.forEach(System.out ::println);

        Long total =asignaturaService.contarTotal();
        System.out.println("Total de asignaturas: " + total);


        Estudiante est = new Estudiante();
        est.setCedula("1712345678");
        est.setNombre("Juan");
        est.setApellido("Perez");
        this.estudianteService.crear(est);
        System.out.println("Estudiante creado: " + est);

        est.setNombre("Juan Carlos");
        this.estudianteService.actualizar(est);
        System.out.println("Estudiante actualizado: " + est);

        this.estudianteService.eliminar(1);
        System.out.println("Estudiante eliminado con ID: " );

      return 0;
     }

}
