package ec.edu.uce.ia.practica.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name ="asignaturas")

@NamedQueries({
    @NamedQuery(name = "Asignatura.buscarPorNivel", query= "SELECT a FROM Asignatura a WHERE a.nivel = :nivel"),
     @NamedQuery(name ="Asignatura.buscarPorNombre" , query = "SELECT a FROM Asignatura a WHERE LOWER(a.nombre) LIKE LOWER(:nombre)"),
      @NamedQuery(name = "Asignatura.contarTotalAsignaturas", query= "SELECT COUNT(a) FROM Asignatura a")
    
})
@Entity
public class Asignatura {

    @Id
    @SequenceGenerator(name ="asig_seq",sequenceName = "asig_seq",allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "asig_seq")
    @Column(name= "asig_id")
    private Integer id;
    @Column(name ="asig_codigo")
    private String codigo;
    @Column(name ="asig_nombre")
    private String nombre;
    @Column(name ="asig_nivel")
    private String nivel;
    @Column(name ="asig_numeroCreditos")
    private Integer numeroCreditos;
    @Column(name ="asig_fechaCreacion")
    private LocalDateTime fechaCreacion;

    @Override
    public String toString() {
        return "Asignatura [codigo=" + codigo + ", nombre=" + nombre + ", nivel=" + nivel + ", numeroCreditos="
                + numeroCreditos + ", fechaCreacion=" + fechaCreacion + "]";
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNivel() {
        return nivel;
    }
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
    public Integer getNumeroCreditos() {
        return numeroCreditos;
    }
    public void setNumeroCreditos(Integer numeroCreditos) {
        this.numeroCreditos = numeroCreditos;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    


}
