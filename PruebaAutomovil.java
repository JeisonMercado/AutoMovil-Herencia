/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jeiso
 */
public class PruebaAutomovil {
    public static void main(String[] args) {
        // Crear instancia de AutoMovil
        AutoMovil auto = new AutoMovil();
        auto.setMarca("Toyota");
        auto.setModelo("Corolla");
        auto.setAnio(2023);
        auto.setColor("Blanco");

        System.out.println("Marca: " + auto.getMarca());
        auto.encender();
        auto.acelerar();

        System.out.println("\n--- Toyota Camry ---");
        
       
        ToyotaCamry toyota = new ToyotaCamry(); 
        toyota.setMarca("Toyota");
        toyota.setModelo("Camry");
        toyota.setAnio(2024);
        toyota.setColor("Rojo");

        System.out.println("Marca: " + toyota.getMarca());
        toyota.encender(); // Método sobrescrito
        toyota.acelerar(); // Método sobrescrito
        
        
        System.out.println("\n--- Honda Accord ---");
        
        HondaAccord honda = new HondaAccord();
        honda.setMarca("Honda");
        honda.setModelo("Accord");
        honda.setAnio(2020);
        honda.setColor("Azul");

        System.out.println("Marca: " + honda.getMarca());
        honda.encender(); // Método sobrescrito
        honda.acelerar(); // Método sobrescrito
    }
}
