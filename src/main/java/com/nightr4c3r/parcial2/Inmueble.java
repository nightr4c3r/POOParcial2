package com.nightr4c3r.parcial2;

public class Inmueble {
    public enum TipoInmueble {
        CASA, APARTAMENTO, FINCA, LOCAL;
    }
    private TipoInmueble tipo;
    private String ciudad;
    private int numeroHabitaciones;
    private int numeroPisos;
    private double precio;

    public Inmueble(){}

    public Inmueble(TipoInmueble tipo, String ciudad, int numeroHabitaciones, int numeroPisos, double precio) {
        this.tipo = tipo;
        this.ciudad = ciudad;
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroPisos = numeroPisos;
        this.precio = precio;
    }

    public TipoInmueble getTipo() {
        return tipo;
    }

    public void setTipo(TipoInmueble tipo) {
        this.tipo = tipo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getNumeroHabitaciones() {
        return numeroHabitaciones;
    }

    public void setNumeroHabitaciones(int numeroHabitaciones) {
        this.numeroHabitaciones = numeroHabitaciones;
    }

    public int getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(int numeroPisos) {
        this.numeroPisos = numeroPisos;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return tipo + " - " + ciudad + ", Hab: " + numeroHabitaciones + ", Pisos: " + numeroPisos + ", $" + precio;
    }
}
