/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jeiso
 */
public class ToyotaCamry extends AutoMovil{
    
    public ToyotaCamry(){
    super();//Llama al constructor del padre
    
    System.out.println("Constructor de ToyotaCamry");


    }
  @Override
  public void encender(){
      System.out.println("El ToyotaCamry Esta Encendido.");
      
  }
  @Override
  public void colocarmarcha(){
      System.out.println("El ToyotaCamry Cambia de Marcha...");
  }
  
  @Override
  public void acelerar(){
      
      System.out.println("El ToyotaCamry Acelera Rapidamente..");
  }
  
  @Override
  public void frenar(){
      System.out.println("El ToyotaCamry Esta frenando...");
  }
  
  @Override
  public void apagar(){
      System.out.println("El ToyotaCamry Esta Apagado");
  }
}

