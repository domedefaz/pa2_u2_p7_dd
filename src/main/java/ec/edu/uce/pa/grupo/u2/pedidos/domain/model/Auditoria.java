package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "auditorias")
@Entity 
public class Auditoria {

    @Id 
    @SequenceGenerator (name = "audi_seq", sequenceName = "audi_seq", allocationSize = 1)
    @GeneratedValue ()
    @Column (name = "aud_id")
    private Integer id;

    @Column (name = "aud_id")
    private String nombreMetodo;

    @Column (name = "aud_id")
    private Long tiempoEjecucion;
    

    //SETTERS y GETTERS
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    
    

}
