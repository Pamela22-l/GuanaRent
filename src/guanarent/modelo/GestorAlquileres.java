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

public class GestorAlquileres {
     /** Atributo que almacena lista alquileres */
     private ArrayList<Alquileres> listaAlquileres;
    /** Atributo que almacena siguiente consecutivo */
    private int siguienteConsecutivo;

    /**
     * Constructor que crea un objeto GestorAlquileres con los datos indicados
     */
    public GestorAlquileres() {
        this.listaAlquileres = new ArrayList<>();
        this.siguienteConsecutivo = 1;
    }

    /**
     * Metodo para insertar
     *
     * @param a un valor de tipo Alquileres
     * @param gestorInq un valor de tipo GestorInquilinos
     * @param gestorViv un valor de tipo GestorVivienda
     *
     * @return una cadena de texto
     */
    public String insertar(Alquileres a, GestorInquilinos gestorInq, GestorVivienda gestorViv) {
        if (gestorInq.buscarPorCedula(a.getCedInquilino()) == null) {
            return "La cédula del inquilino no existe.";
        }
        if (gestorViv.buscarPorId(a.getIdVivienda()) == null) {
            return "El id de la vivienda no existe.";
        }
        if (buscarPorNumero(a.getNumAlquiler()) != null) {
            return "Ese número de alquiler ya existe.";
        }
        listaAlquileres.add(a);
        return "OK";
    }

    /**
     * Metodo para buscar por numero
     *
     * @param numAlquiler un numero entero
     *
     * @return un valor de tipo Alquileres
     */
    public Alquileres buscarPorNumero(int numAlquiler) {
        for (Alquileres a : listaAlquileres) {
            if (a.getNumAlquiler() == numAlquiler) {
                return a;
            }
        }
        return null;
    }
    /**
     * Metodo para modificar estado
     *
     * @param numAlquiler un numero entero
     * @param nuevoEstado una cadena de texto
     *
     * @return un valor booleano
     */
    public boolean modificarEstado(int numAlquiler, String nuevoEstado) {
        Alquileres a = buscarPorNumero(numAlquiler);
        if (a == null) {
            return false;
        }
        a.setEstado(nuevoEstado);
        return true;

    }
    /**
     * Metodo para modificar
     *
     * @param numAlquiler un numero entero
     * @param cantMeses un numero entero
     * @param numAdultos un numero entero
     * @param numNinos un numero entero
     * @param depositoGarantia un numero decimal
     * @param precioAlquiler un numero decimal
     * @param porcIncremAnual un numero decimal
     *
     * @return un valor booleano
     */
    public boolean modificar(int numAlquiler, int cantMeses, int numAdultos, int numNinos,
        double depositoGarantia, double precioAlquiler, double porcIncremAnual) {

    Alquileres a = buscarPorNumero(numAlquiler);

    if (a == null) {
        return false;
    }

    a.setCantMeses(cantMeses);
    a.setNumAdultos(numAdultos);
    a.setNumNinos(numNinos);
    a.setDepositoGarantia(depositoGarantia);
    a.setPrecioAlquiler(precioAlquiler);
    a.setPorcIncremAnual(porcIncremAnual);

    return true;
}
    
    /**
     * Metodo para generar siguiente numero
     *
     * @return un numero entero
     */
    public int generarSiguienteNumero() {
        int max = 0;
        for (Alquileres a : listaAlquileres) {
            if (a.getNumAlquiler() > max) {
                max = a.getNumAlquiler();
            }
        }
        return max + 1;
    }

    /**
     * Metodo para eliminar
     *
     * @param numAlquiler un numero entero
     *
     * @return un valor booleano
     */
    public boolean eliminar(int numAlquiler) {
        Alquileres a = buscarPorNumero(numAlquiler);
        if (a == null) {
            return false;
        }
        listaAlquileres.remove(a);
        return true;
    }

    /**
     * Metodo para mostrar todos
     *
     * @return una lista
     */
    public ArrayList<Alquileres> mostrarTodos() {
        return listaAlquileres;
    }   
}
