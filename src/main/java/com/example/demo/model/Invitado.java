package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Invitado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private boolean asistencia;
    private boolean aprobado;
    private String regalo;
    private String merienda;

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
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public Boolean getAsistencia() {
        return asistencia;
    }
    public void setAsistencia(Boolean asistencia) {
        this.asistencia = asistencia;
    }
    public boolean getAprobado() {
        return aprobado;
    }
    public void setAprobado(boolean aprobado) {
        this.aprobado = aprobado;
    }
    public String getRegalo() {
        return regalo;
    }
    public void setRegalo(String regalo) {
        this.regalo = regalo;
    }
    public String getMerienda() {
        return merienda;
    }
    public void setMerienda(String merienda) {
        this.merienda = merienda;
    }

}
