/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Universidad;

import Logica_notas.Estudiante;
import Logica_notas.Materia;
import java.util.Scanner;


/**
 *
 * @author david
 */
public class Main {
     public static void main(String[] args) {
     
      String nombre_estu,apellido;  
      String nombre_mat;
       Scanner s = new Scanner(System.in);
      double Nota_fin = 0;
      
      
         System.out.println("nombre del estudiante");
         nombre_estu= s.nextLine();
         
         System.out.println("apellido del estudiante");
         apellido = s.nextLine();
         //crar odjeto tipo materia
             
         System.out.println("nombre de la materia cursada ");
         nombre_mat = s.nextLine();
         
         System.out.println("nota final de la asignatura ");
         Nota_fin =s.nextDouble();
         //odjeto persona 
         Materia odjmateria = new Materia(nombre_mat,Nota_fin);
         
         Estudiante odjestudiante = new Estudiante(nombre_estu,apellido,odjmateria);
         
         //imprimir datos 
         
         System.out.println("nombre del estudiante es "+odjestudiante.getNombre_estu());
         System.out.println("apellido del estudiante es "+odjestudiante.getApellido());
         System.out.println("la materia que esta cursando el estudiante es"+odjestudiante.getOdjmateria().getNombre_mat());
         System.out.println("ls nota final del estudiantes es "+odjestudiante.getOdjmateria().getNota_fin());
         
         
         
         
     }
    
}
