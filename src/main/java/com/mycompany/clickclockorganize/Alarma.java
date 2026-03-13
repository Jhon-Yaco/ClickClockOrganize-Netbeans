package com.mycompany.clickclockorganize;

/**
 * Esta clase es el MOLDE (o POJO) que define qué es una "Alarma".
 * Contiene los campos que tendrá cada alarma y los métodos para acceder a ellos.
 */
public class Alarma {

    // --- Los "atributos" de cada alarma ---
    private int id;
    private String hora;
    private String dias;
    private String tono;
    private boolean activa;

    // --- ¡¡ GUARDAR LOS MINUTOS A POSPONER!! ---
    private int posponer;

    // --- Métodos para "leer" (Getters) ---

    public int getId() {
        return id;
    }

    public String getHora() {
        return hora;
    }

    public String getDias() {
        return dias;
    }

    public String getTono() {
        return tono;
    }

    public boolean isActiva() {
        return activa;
    }
    
    // --- Nuevo método para leer el tiempo a posponer ---
    public int getPosponer() {
        return posponer;
    }

    // --- Métodos para "cambiar" los ingredientes (Setters) ---

    public void setId(int id) {
        this.id = id;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setDias(String dias) {
        this.dias = dias;
    }

    public void setTono(String tono) {
        this.tono = tono;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    // --- Nuevo método para establecer el tiempo a posponer ---
    public void setPosponer(int posponer) {
        this.posponer = posponer;
    }
}