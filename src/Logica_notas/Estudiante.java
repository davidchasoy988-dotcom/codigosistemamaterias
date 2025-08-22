/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_notas;

/**
 *
 * @author david
 */
public class Estudiante {
    public String Nombre_estu;
    public String Apellido;
    public Materia odjmateria;

    public Estudiante() {
    }

    public Estudiante(String Nombre_estu, String Apellido, Materia odjmateria) {
        this.Nombre_estu = Nombre_estu;
        this.Apellido = Apellido;
        this.odjmateria = odjmateria;
    }

    public String getNombre_estu() {
        return Nombre_estu;
    }

    public void setNombre_estu(String Nombre_estu) {
        this.Nombre_estu = Nombre_estu;
    }

  
    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public Materia getOdjmateria() {
        return odjmateria;
    }

    public void setOdjmateria(Materia odjmateria) {
        this.odjmateria = odjmateria;
    }
    
    
}
