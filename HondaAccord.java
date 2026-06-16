/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jeiso
 */
public class HondaAccord extends AutoMovil{
    public HondaAccord(){
    super();//Llama al constructor del padre
    
    System.out.println("Constructor de AutoMovil");


    }
  @Override
  public void encender(){
      System.out.println("El HondaAccord Esta Encendido.");
      
  }
  @Override
  public void colocarmarcha(){
      System.out.println("El HondaAccord Cambia de Marcha...");
  }
  
  @Override
  public void acelerar(){
      
      System.out.println("El HondaAccord Acelera Rapidamente..");
  }
  
  @Override
  public void frenar(){
      System.out.println("El HondaAccord Esta frenando...");
  }
  
  @Override
  public void apagar(){
      System.out.println("El HondaAccord Esta Apagado");
  }
}

