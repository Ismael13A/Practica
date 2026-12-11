package ec.edu.uce.ia.practica.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name= "auditorias")

public class Auditoria {

    @Id
    @SequenceGenerator(name = "audi_seq", sequenceName="audi_seq", allocationSize = 1 )
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator = "audi_seq")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombreMetodo")
    private String nombreMetodo;
    @Column(name = "audi_argumentos")
    private String argumentos;
    @Column(name = "audi_fechaEjecucion")
    private LocalDateTime fechaEjecucion; 
    @Column(name = "audi_tiempoEjecucion")
    private Long tiempoEjecucion;


    
    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", argumentos=" + argumentos
                + ", fechaEjecucion=" + fechaEjecucion + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
    public String getArgumentos() {
        return argumentos;
    }
    public void setArgumentos(String argumentos) {
        this.argumentos = argumentos;
    }
    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }


    

}
