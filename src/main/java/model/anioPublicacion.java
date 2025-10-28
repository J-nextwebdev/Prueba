package model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "anioPublicacion")
public class anioPublicacion {
    @SequenceGenerator(name= "anioPublicacionSEQ",
            sequenceName = "aniopublicacionSEQ",
            allocationSize=1,
            initialValue=1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "anioPublicacionSEQ")
    @Id
    private Integer id;
    private String anio;
    private String descripcion;
    @OneToMany(mappedBy = "anioPublicacion", cascade = CascadeType.ALL)
    private Set<Publicacion> publicaciones;

    public Set<Publicacion> getPublicaciones() {
        return publicaciones;
    }

    public void setPublicaciones(Set<Publicacion> publicaciones) {
        this.publicaciones = publicaciones;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public anioPublicacion(String anio, String descripcion, Set<Publicacion> publicaciones) {
        this.anio = anio;
        this.descripcion = descripcion;
        this.publicaciones = publicaciones;
    }

    public anioPublicacion() {}

}

