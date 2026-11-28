package com.example.model;

public abstract class Actividad implements  Gestionable{

    private String titulo;
    private String descripcion;
    private boolean completada;

    public Actividad(String titulo, String descripcion){
        setTitulo(titulo);
        setDescripcion(descripcion);
        this.completada = false;
    }


    public void marcarComoCompletada(){
        this.completada = true;
    }

    public boolean estaCompletada(){
        return this.completada;
    }

    public abstract String obtenerResumen();

    // GETTERS


    public boolean isCompletada() {
        return completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    // SETTERS


    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()){
            System.out.println("El titulo no puede estar vacio");
        }
        else {
            this.titulo = titulo;
            System.out.println("Titulo actualizado correctamente: " + titulo);
        }

    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()){
            System.out.println("La descripción no puede estar vacia");
        }
        else {
            this.descripcion = descripcion;
            System.out.println("Descripción actualizada correctamente");
        }

    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}
