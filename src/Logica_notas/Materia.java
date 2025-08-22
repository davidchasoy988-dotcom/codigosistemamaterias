/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_notas;

/**
 *
 * @author david
 */
public class Materia {
    
 public String nombre_mat;
 public double Nota_fin;

    public Materia() {
    }

    public Materia(String nombre_mat, double Nota_fin) {
        this.nombre_mat = nombre_mat;
        this.Nota_fin = Nota_fin;
    }

    public String getNombre_mat() {
        return nombre_mat;
    }

    public void setNombre_mat(String nombre_mat) {
        this.nombre_mat = nombre_mat;
    }

 
    public double getNota_fin() {
        return Nota_fin;
    }

    public void setNota_fin(double Nota_fin) {
        this.Nota_fin = Nota_fin;
    }
 
    
    
    
}
