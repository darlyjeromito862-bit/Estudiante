/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Asus
 */
public class Estudiante {
    

//LOS ATRIBUTOS
public String Nombre;
public String Apellido;
//crear obgbeto para la Asociacion 
public Materia objMateria;

//Constructores
public Estudiante(){
    
}

    public Estudiante(String Nombre, String Apellido, Materia objMateria) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.objMateria = objMateria;
    }
//Setters y getters
    public String getNombre() {
        return Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public Materia getObjMateria() {
        return objMateria;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public void setObjMateria(Materia objMateria) {
        this.objMateria = objMateria;
    }

   
  
    }
