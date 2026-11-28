package com.example.model;

public class TareaEstudio extends Actividad{

    private String materia;

    public TareaEstudio(String titulo, String descripcion, String materia){
        super(titulo, descripcion);
        setMateria(materia);
    }

    // GETTERS

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        if (materia == null || materia.trim().isEmpty()){
            System.out.println("La materia no puede estar vacia");
        }
        else {
            this.materia = materia;
            System.out.println("Materia actualizada con exito");
        }
    }

    @Override
    public String obtenerResumen(){
        return this.materia + this.getTitulo() + this.getDescripcion() + this.isCompletada();
    }
}
