/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guanarent.modelo;

/**
 * Representa a un propietario de una o varias viviendas registradas
 * en el sistema GuanaRent
 *
 * @author User
 */
public class Propietario {
        /** Atributo que almacena ced propiet */
        private String cedPropiet;
    /** Atributo que almacena nom propiet */
    private String nomPropiet;
    /** Atributo que almacena genero */
    private String genero;
    /** Atributo que almacena direccion */
    private String direccion;
    /** Atributo que almacena telefono */
    private String telefono;
    /** Atributo que almacena email */
    private String email;
    
/**
 * Constructor que crea un objeto Propietario con los datos indicados
 *
 * @param cedPropiet una cadena de texto
 * @param nomPropiet una cadena de texto
 * @param genero una cadena de texto
 * @param direccion una cadena de texto
 * @param telefono una cadena de texto
 * @param email una cadena de texto
 */
public Propietario(String cedPropiet, String nomPropiet, String genero, 
    String direccion, String telefono, String email) {
    this.cedPropiet = cedPropiet;
    this.nomPropiet = nomPropiet;
    this.genero = genero;
    this.direccion = direccion;
    this.telefono = telefono;
    this.email = email;
    }

    /**
     * Devuelve una cadena de texto con el valor de ced propiet
     *
     * @return ced propiet
     */
    public String getCedPropiet() {
        return cedPropiet;
    }

    /**
     * Cambia el valor de ced propiet
     *
     * @param cedPropiet nuevo valor de ced propiet
     */
    public void setCedPropiet(String cedPropiet) {
        this.cedPropiet = cedPropiet;
    }

    /**
     * Devuelve una cadena de texto con el valor de nom propiet
     *
     * @return nom propiet
     */
    public String getNomPropiet() {
        return nomPropiet;
    }

    /**
     * Cambia el valor de nom propiet
     *
     * @param nomPropiet nuevo valor de nom propiet
     */
    public void setNomPropiet(String nomPropiet) {
        this.nomPropiet = nomPropiet;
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
    @Override
    public String toString() {
        return "Propietario{" + "cedPropiet=" + cedPropiet + ", nomPropiet=" + nomPropiet 
                + ", genero=" + genero + ", direccion=" + direccion 
                + ", telefono=" + telefono + ", email=" + email + '}';
    }
}
