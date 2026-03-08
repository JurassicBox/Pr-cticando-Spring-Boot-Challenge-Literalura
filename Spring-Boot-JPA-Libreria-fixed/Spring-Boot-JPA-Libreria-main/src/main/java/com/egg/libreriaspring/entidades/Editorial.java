package com.egg.libreriaspring.entidades;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import org.hibernate.annotations.SQLDelete;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@EntityListeners(AuditingEntityListener.class)
@SQLDelete(sql = "UPDATE editorial SET alta = false WHERE id = ?")
public class Editorial {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String nombre;
    private Boolean alta;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime creacion;

    @LastModifiedDate
    private LocalDateTime modificacion;

    @OneToMany(mappedBy = "editorial")
    private List<Libro> libros;

    public Editorial() {}

    public Editorial(String id, String nombre, Boolean alta, List<Libro> libros) {
        this.id = id;
        this.nombre = nombre;
        this.alta = alta;
        this.libros = libros;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Boolean getAlta() { return alta; }
    public void setAlta(Boolean alta) { this.alta = alta; }

    public LocalDateTime getCreacion() { return creacion; }
    public void setCreacion(LocalDateTime creacion) { this.creacion = creacion; }

    public LocalDateTime getModificacion() { return modificacion; }
    public void setModificacion(LocalDateTime modificacion) { this.modificacion = modificacion; }

    public List<Libro> getLibros() { return libros; }
    public void setLibros(List<Libro> libros) { this.libros = libros; }
}
