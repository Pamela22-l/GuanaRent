/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guanarent.modelo;

/**
 *
 * @author User
 */
import java.util.ArrayList;

public class GestorInquilinos {
    /** Atributo que almacena lista inquilinos */
    private ArrayList<Inquilino> listaInquilinos;

    /**
     * Constructor que crea un objeto GestorInquilinos con los datos indicados
     */
    public GestorInquilinos() {
        this.listaInquilinos = new ArrayList<>();
    }

    /**
     * Metodo para insertar
     *
     * @param i un valor de tipo Inquilino
     *
     * @return un valor booleano
     */
    public boolean insertar(Inquilino i) {
        if (buscarPorCedula(i.getCedInqui()) != null) {
            return false;
        }
        listaInquilinos.add(i);
        return true;
    }

    /**
     * Metodo para buscar por cedula
     *
     * @param cedula una cadena de texto
     *
     * @return un valor de tipo Inquilino
     */
    public Inquilino buscarPorCedula(String cedula) {
        for (Inquilino i : listaInquilinos) {
            if (i.getCedInqui().equals(cedula)) {
                return i;
            }
        }
        return null;
    }

    /**
     * Metodo para modificar
     *
     * @param cedula una cadena de texto
     * @param nombre una cadena de texto
     * @param genero una cadena de texto
     * @param fechNac un valor de tipo java.time.LocalDate
     * @param direccion una cadena de texto
     * @param telefono una cadena de texto
     * @param email una cadena de texto
     * @param ocupacion una cadena de texto
     *
     * @return un valor booleano
     */
    public boolean modificar(String cedula, String nombre, String genero, 
                              java.time.LocalDate fechNac, String direccion, 
                              String telefono, String email, String ocupacion) {
        Inquilino i = buscarPorCedula(cedula);
        if (i == null) {
            return false;
        }
        i.setNomInqui(nombre);
        i.setGenero(genero);
        i.setFechNac(fechNac);
        i.setDireccion(direccion);
        i.setTelefono(telefono);
        i.setEmail(email);
        i.setOcupacion(ocupacion);
        return true;
    }

    /**
     * Metodo para eliminar
     *
     * @param cedula una cadena de texto
     *
     * @return un valor booleano
     */
    public boolean eliminar(String cedula) {
        Inquilino i = buscarPorCedula(cedula);
        if (i == null) {
            return false;
        }
        listaInquilinos.remove(i);
        return true;
    }

    /**
     * Metodo para mostrar todos
     *
     * @return una lista
     */
    public ArrayList<Inquilino> mostrarTodos() {
        return listaInquilinos;
    }

}
