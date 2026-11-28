package com.example.model;

public class TareaPersonal extends Actividad{

    private String prioridad;

    public TareaPersonal(String titulo, String descripcion, String prioridad){
        super(titulo, descripcion);
        setPrioridad(prioridad);
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        if (prioridad == null || prioridad.trim().isEmpty()){
            System.out.println("La prioridad no puede estar vacia");
        }
        else {
            this.prioridad = prioridad;
            System.out.println("Prioridad actualizada correctamente");
        }
    }

    @Override
    public String obtenerResumen(){
        return this.prioridad + this.getTitulo() + this.getDescripcion() + this.isCompletada();
    }
}
