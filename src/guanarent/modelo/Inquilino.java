/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guanarent.modelo;

/**
 *
 * @author User
 */
import java.time.LocalDate;

public class Inquilino {
     /** Atributo que almacena ced inqui */
     private String cedInqui;
    /** Atributo que almacena nom inqui */
    private String nomInqui;
    /** Atributo que almacena genero */
    private String genero;
    /** Atributo que almacena fech nac */
    private LocalDate fechNac;
    /** Atributo que almacena direccion */
    private String direccion;
    /** Atributo que almacena telefono */
    private String telefono;
    /** Atributo que almacena email */
    private String email;
    /** Atributo que almacena ocupacion */
    private String ocupacion; 
    
/**
 * Constructor que crea un objeto Inquilino con los datos indicados
 *
 * @param cedInqui una cadena de texto
 * @param nomInqui una cadena de texto
 * @param genero una cadena de texto
 * @param fechNac una fecha
 * @param direccion una cadena de texto
 * @param telefono una cadena de texto
 * @param email una cadena de texto
 * @param ocupacion una cadena de texto
 */
public Inquilino(String cedInqui, String nomInqui, String genero, LocalDate fechNac,
                      String direccion, String telefono, String email, String ocupacion) {
    this.cedInqui = cedInqui;
    this.nomInqui = nomInqui;
    this.genero = genero;
    this.fechNac = fechNac;
    this.direccion = direccion;
    this.telefono = telefono;
    this.email = email;
    this.ocupacion = ocupacion;
    }

    /**
     * Devuelve una cadena de texto con el valor de ced inqui
     *
     * @return ced inqui
     */
    public String getCedInqui() {
        return cedInqui;
    }

    /**
     * Cambia el valor de ced inqui
     *
     * @param cedInqui nuevo valor de ced inqui
     */
    public void setCedInqui(String cedInqui) {
        this.cedInqui = cedInqui;
    }

    /**
     * Devuelve una cadena de texto con el valor de nom inqui
     *
     * @return nom inqui
     */
    public String getNomInqui() {
        return nomInqui;
    }

    /**
     * Cambia el valor de nom inqui
     *
     * @param nomInqui nuevo valor de nom inqui
     */
    public void setNomInqui(String nomInqui) {
        this.nomInqui = nomInqui;
    }

    /**
     * Devuelve una cadena de texto con el valor de genero
     *
     * @return genero
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Cambia el valor de genero
     *
     * @param genero nuevo valor de genero
     */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * Devuelve una fecha con el valor de fech nac
     *
     * @return fech nac
     */
    public LocalDate getFechNac() {
        return fechNac;
    }

    /**
     * Cambia el valor de fech nac
     *
     * @param fechNac nuevo valor de fech nac
     */
    public void setFechNac(LocalDate fechNac) {
        this.fechNac = fechNac;
    }

    /**
     * Devuelve una cadena de texto con el valor de direccion
     *
     * @return direccion
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Cambia el valor de direccion
     *
     * @param direccion nuevo valor de direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Devuelve una cadena de texto con el valor de telefono
     *
     * @return telefono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Cambia el valor de telefono
     *
     * @param telefono nuevo valor de telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve una cadena de texto con el valor de email
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Cambia el valor de email
     *
     * @param email nuevo valor de email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Devuelve una cadena de texto con el valor de ocupacion
     *
     * @return ocupacion
     */
    public String getOcupacion() {
        return ocupacion;
    }

    /**
     * Cambia el valor de ocupacion
     *
     * @param ocupacion nuevo valor de ocupacion
     */
    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }
    @Override
    public String toString() {
        return "Inquilino{" + "cedInqui=" + cedInqui + ", nomInqui=" + nomInqui 
                + ", genero=" + genero + ", fechNac=" + fechNac 
                + ", direccion=" + direccion + ", telefono=" + telefono 
                + ", email=" + email + ", ocupacion=" + ocupacion + '}';
    }
}
