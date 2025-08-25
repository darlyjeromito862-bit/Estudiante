/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_Cliente;

import java.util.Scanner;
import Logica_Negocio.Materia;
import Logica_Negocio.Estudiante;


/**
 *
 * @author Asus
 */
public class Prueba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String Nombre;
        String Apellido;
        String NomMateria;
        double Nota_final;
        
        Scanner scan=new Scanner(System.in);
        
        System.out.println("Digite el nombre del estudiante");
        Nombre=scan.nextLine();
        System.out.println("Digite el apellido del estudiante");
        Apellido=scan.nextLine();
        
        //craer objeto de tipo materia
        
        System.out.println("Digite el nombre de la materia");
        NomMateria=scan.nextLine();
        System.out.println("Digite la nota final");
        Nota_final=scan.nextDouble();
        
        //crear objetos de tipo estudiante
        Materia objMateria=new Materia(NomMateria,Nota_final);
        Estudiante objEstudiante=new Estudiante(Nombre,Apellido,objMateria);
        System.out.println("El nombre del estudiante es:"+"\t"+objEstudiante.getNombre());
        System.out.println("El apellido de la persona es:"+"\t"+objEstudiante.getApellido());
        System.out.println("La materia que cursade la persona es:"+"\t"+objEstudiante.getObjMateria().getNombre());
        System.out.println("La nota final es:\t" + objEstudiante.getObjMateria().getNota_final());
        scan.close();
    }
    
}
