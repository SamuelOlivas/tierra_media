package org.hlanz.model;

import javax.persistence.*;
import java.util.Collection;

@Entity
@Table(name = "TablaRaza")
public class Raza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "habilidad_especial", nullable = false, length = 150)
    private String habilidadEspecial;

    @Column(name = "reino_origen", nullable = false, length = 100)
    private String reinoOrigen;

    @Column(name = "esperanza_vida", nullable = false)
    private Integer esperanzaVida;

    @OneToMany(mappedBy = "raza", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Collection<Personaje> personajes;

    // Constructor vacio
    public Raza() {
    }

    // Constructor con parametros
    public Raza(Long id, String nombre, String habilidadEspecial, String reinoOrigen, Integer esperanzaVida,
            Collection<Personaje> personajes) {
        this.id = id;
        this.nombre = nombre;
        this.habilidadEspecial = habilidadEspecial;
        this.reinoOrigen = reinoOrigen;
        this.esperanzaVida = esperanzaVida;
        this.personajes = personajes;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHabilidadEspecial() {
        return habilidadEspecial;
    }

    public void setHabilidadEspecial(String habilidadEspecial) {
        this.habilidadEspecial = habilidadEspecial;
    }

    public String getReinoOrigen() {
        return reinoOrigen;
    }

    public void setReinoOrigen(String reinoOrigen) {
        this.reinoOrigen = reinoOrigen;
    }

    public Integer getEsperanzaVida() {
        return esperanzaVida;
    }

    public void setEsperanzaVida(Integer esperanzaVida) {
        this.esperanzaVida = esperanzaVida;
    }

    public Collection<Personaje> getPersonajes() {
        return personajes;
    }

    public void setPersonajes(Collection<Personaje> personajes) {
        this.personajes = personajes;
    }

    @Override
    public String toString() {
        return "Raza{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", habilidadEspecial='" + habilidadEspecial + '\'' +
                ", reinoOrigen='" + reinoOrigen + '\'' +
                ", esperanzaVida=" + esperanzaVida +
                '}';
    }
}
