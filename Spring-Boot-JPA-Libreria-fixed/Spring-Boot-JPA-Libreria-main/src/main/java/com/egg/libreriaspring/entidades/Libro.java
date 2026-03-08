package com.egg.libreriaspring.entidades;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import org.hibernate.annotations.SQLDelete;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@EntityListeners(AuditingEntityListener.class)
@SQLDelete(sql = "UPDATE libro SET alta = false WHERE id = ?")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String isbn;
    private String titulo;
    private Integer anio;
    private Integer ejemplares;
    private Integer ejemplaresPrestados;
    private Integer ejemplaresRestantes;
    private Boolean alta;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime creacion;

    @LastModifiedDate
    private LocalDateTime modificacion;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Autor autor;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Editorial editorial;

    public Libro() {}

    public Libro(String id, String isbn, String titulo, Integer anio, Integer ejemplares,
                 Integer ejemplaresPrestados, Integer ejemplaresRestantes, Boolean alta,
                 Autor autor, Editorial editorial) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.anio = anio;
        this.ejemplares = ejemplares;
        this.ejemplaresPrestados = ejemplaresPrestados;
        this.ejemplaresRestantes = ejemplaresRestantes;
        this.alta = alta;
        this.autor = autor;
        this.editorial = editorial;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public Integer getEjemplares() { return ejemplares; }
    public void setEjemplares(Integer ejemplares) { this.ejemplares = ejemplares; }

    public Integer getEjemplaresPrestados() { return ejemplaresPrestados; }
    public void setEjemplaresPrestados(Integer ejemplaresPrestados) { this.ejemplaresPrestados = ejemplaresPrestados; }

    public Integer getEjemplaresRestantes() { return ejemplaresRestantes; }
    public void setEjemplaresRestantes(Integer ejemplaresRestantes) { this.ejemplaresRestantes = ejemplaresRestantes; }

    public Boolean getAlta() { return alta; }
    public void setAlta(Boolean alta) { this.alta = alta; }

    public LocalDateTime getCreacion() { return creacion; }
    public void setCreacion(LocalDateTime creacion) { this.creacion = creacion; }

    public LocalDateTime getModificacion() { return modificacion; }
    public void setModificacion(LocalDateTime modificacion) { this.modificacion = modificacion; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    public Editorial getEditorial() { return editorial; }
    public void setEditorial(Editorial editorial) { this.editorial = editorial; }
}
