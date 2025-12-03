package Veterinaria;

// ANTIPATRÓN CORREGIDO: GOD OBJECT
// Problema original: La clase Animal tenía demasiadas responsabilidades:
// - Gestionar datos del animal
// - Asignar padecimientos aleatorios
// - Interactuar con el usuario (Scanner)
// - Mostrar información
//
// Solución: Se separaron las responsabilidades en clases distintas

public abstract class Animal {
    
    public enum Padecimiento {
        GRIPE, FRACTURA, INFECCION, OTRO
    }

    protected String nombre;
    protected String colorPelaje;
    protected String comidaFavorita;
    protected Padecimiento padecimiento;

    public Animal(String nombre, String colorPelaje, String comidaFavorita) {
        this.nombre = nombre;
        this.colorPelaje = colorPelaje;
        this.comidaFavorita = comidaFavorita;
    }

    public abstract void tratarAnimal();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColorPelaje() {
        return colorPelaje;
    }

    public void setColorPelaje(String colorPelaje) {
        this.colorPelaje = colorPelaje;
    }

    public String getComidaFavorita() {
        return comidaFavorita;
    }

    public void setComidaFavorita(String comidaFavorita) {
        this.comidaFavorita = comidaFavorita;
    }

    public Padecimiento getPadecimiento() {
        return padecimiento;
    }

    public void setPadecimiento(Padecimiento padecimiento) {
        this.padecimiento = padecimiento;
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s\nColor de Pelaje: %s\nComida Favorita: %s\nPadecimiento: %s", nombre, colorPelaje, comidaFavorita, padecimiento != null ? padecimiento : "Ninguno");
    }
}