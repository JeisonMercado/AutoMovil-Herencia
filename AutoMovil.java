/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jeiso
 */
public class AutoMovil {
      private String marca;
    private String modelo;
    private String color;
    private int anio;
    private boolean acelerar, apagar;
    
 
    public AutoMovil() {
        System.out.println("Constructor de AutoMovil");
    }

    // Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Metodos
    public void encender() {
        System.out.println("El Vehiculo Esta Encendido.");
    }

    public void colocarmarcha() {
        System.out.println("El vehiculo Cambio de Marcha.");
    }

    public void acelerar() {
        System.out.println("El Vehiculo se mueve hacia adelante...");
    }

    public void frenar() {
        System.out.println("El Vehiculo Esta Frenando...");
    }

    public void apagar() {
        System.out.println("El Vehiculo Esta Apagado");
    }
}

