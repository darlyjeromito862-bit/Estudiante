/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Asus
 */
public class Materia {
    // Atributos
    public String Nombre;
    public double Nota_final;
     
    // Constructores

    public Materia(String Nombre, double Nota_final) {
        this.Nombre = Nombre;
        this.Nota_final = Nota_final;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public double getNota_final() {
        return Nota_final;
    }

    public void setNota_final(double Nota_final) {
        this.Nota_final = Nota_final;
    }
    
}
  
    
    
    
    

