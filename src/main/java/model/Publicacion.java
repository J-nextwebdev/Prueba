package model;

import jakarta.persistence.*;
@Entity
@Table(name = "Publicacion")
public class Publicacion {

    @SequenceGenerator(name= "publicacionSEQ",
            sequenceName = "publicacionseq",
            allocationSize=1,
            initialValue=1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "publicacionSEQ")
    @Id
    private Integer id;
    private String fechaPublicacion;
    private String nombrePublicacion;
    private String descripcionPublicacion;
    private Boolean restrictiva = false;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @ManyToOne(fetch=FetchType.LAZY,optional = false)
    @JoinColumn(name="anioPublicacion_id")
    private anioPublicacion anioPublicacion;

    public anioPublicacion getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(anioPublicacion anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public Publicacion(String fechaPublicacion, String nombrePublicacion, String descripcionPublicacion, Boolean restrictiva) {
        this.fechaPublicacion = fechaPublicacion;
        this.nombrePublicacion = nombrePublicacion;
        this.descripcionPublicacion = descripcionPublicacion;
        this.restrictiva = restrictiva;
    }

    public Publicacion() {

    }


    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getNombrePublicacion() {
        return nombrePublicacion;
    }

    public void setNombrePublicacion(String nombrePublicacion) {
        this.nombrePublicacion = nombrePublicacion;
    }

    public String getDescripcionPublicacion() {
        return descripcionPublicacion;
    }

    public void setDescripcionPublicacion(String descripcionPublicacion) {
        this.descripcionPublicacion = descripcionPublicacion;
    }

    public Boolean getRestrictiva() {
        return restrictiva;
    }

    public void setRestrictiva(Boolean restrictiva) {
        this.restrictiva = restrictiva;
    }

    @Override
    public String toString() {
        return "Publicacion{" +
                "id=" + id +
                ", fechaPublicacion='" + fechaPublicacion + '\'' +
                ", nombrePublicacion='" + nombrePublicacion + '\'' +
                ", descripcionPublicacion='" + descripcionPublicacion + '\'' +
                ", restrictiva=" + restrictiva +
                '}';
    }
}
