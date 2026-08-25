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

public class GestorPropietarios {
     /** Atributo que almacena lista propietarios */
     private ArrayList<Propietario> listaPropietarios;

    /**
     * Constructor que crea un objeto GestorPropietarios con los datos indicados
     */
    public GestorPropietarios() {
        this.listaPropietarios = new ArrayList<>();

    }
        /**
         * Metodo para insertar
         *
         * @param p un valor de tipo Propietario
         *
         * @return un valor booleano
         */
        public boolean insertar(Propietario p) {
        if (buscarPorCedula(p.getCedPropiet()) != null) {
            return false; // ya existe, no se inserta
        }
        listaPropietarios.add(p);
        return true; // se insertó correctamente
    }

    /**
     * Metodo para buscar por cedula
     *
     * @param cedula una cadena de texto
     *
     * @return un valor de tipo Propietario
     */
    public Propietario buscarPorCedula(String cedula) {
        for (Propietario p : listaPropietarios) {
            if (p.getCedPropiet().equals(cedula)) {
                return p;
            }
        }
        return null; // no se encontró
    }
       /**
        * Metodo para modificar
        *
        * @param cedula una cadena de texto
        * @param nombre una cadena de texto
        * @param genero una cadena de texto
        * @param direccion una cadena de texto
        * @param telefono una cadena de texto
        * @param email una cadena de texto
        *
        * @return un valor booleano
        */
       public boolean modificar(String cedula, String nombre, String genero, 
                              String direccion, String telefono, String email) {
        Propietario p = buscarPorCedula(cedula);
        if (p == null) {
            return false; // no existe, no se puede modificar
        }
        p.setNomPropiet(nombre);
        p.setGenero(genero);
        p.setDireccion(direccion);
        p.setTelefono(telefono);
        p.setEmail(email);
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
        Propietario p = buscarPorCedula(cedula);
        if (p == null) {
            return false; // no existe, no se puede eliminar
        }
        listaPropietarios.remove(p);
        return true;
    }

    /**
     * Metodo para mostrar todos
     *
     * @return una lista
     */
    public ArrayList<Propietario> mostrarTodos() {
        return listaPropietarios;
    } 
}
