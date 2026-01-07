/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.gestionlibros.modelo;

public class LibroDigital extends Libro {
    private double tamanoArchivo; // Usamos double para MB

    public LibroDigital(String titulo, String autor, double tamanoArchivo) {
        super(titulo, autor); // Llama al constructor de Libro
        this.tamanoArchivo = tamanoArchivo;
    }

    public double getTamanoArchivo() { return tamanoArchivo; }
    public void setTamanoArchivo(double tamanoArchivo) { this.tamanoArchivo = tamanoArchivo; }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Tamaño: " + tamanoArchivo + " MB (Digital)";
    }
}
