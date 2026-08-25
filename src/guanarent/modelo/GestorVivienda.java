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

public class GestorVivienda {
     /** Atributo que almacena lista viviendas */
     private ArrayList<Vivienda> listaViviendas;

    /**
     * Constructor que crea un objeto GestorVivienda con los datos indicados
     */
    public GestorVivienda() {
        this.listaViviendas = new ArrayList<>();
    }

    /**
     * Metodo para insertar
     *
     * @param v un valor de tipo Vivienda
     *
     * @return un valor booleano
     */
    public boolean insertar(Vivienda v) {
        if (buscarPorId(v.getIdVivienda()) != null) {
            return false;
        }
        listaViviendas.add(v);
        return true;
    }

    /**
     * Metodo para buscar por id
     *
     * @param id una cadena de texto
     *
     * @return un valor de tipo Vivienda
     */
    public Vivienda buscarPorId(String id) {
        for (Vivienda v : listaViviendas) {
            if (v.getIdVivienda().equals(id)) {
                return v;
            }
        }
        return null;
    }

    /**
     * Metodo para modificar
     *
     * @param id una cadena de texto
     * @param descripcion una cadena de texto
     * @param direccion una cadena de texto
     * @param mtsConstrucc un numero decimal
     * @param mtsLote un numero decimal
     * @param tipoConstruccion una cadena de texto
     * @param cochera un valor booleano
     * @param cantHabitac un numero entero
     * @param cantBanios un numero decimal
     * @param carretera una cadena de texto
     * @param precioBase un numero decimal
     * @param depositoGarantia un numero decimal
     * @param propietario un valor de tipo Propietario
     * @param estado una cadena de texto
     *
     * @return un valor booleano
     */
    public boolean modificar(String id, String descripcion, String direccion, double mtsConstrucc,
                              double mtsLote, String tipoConstruccion, boolean cochera, 
                              int cantHabitac, double cantBanios, String carretera,
                              double precioBase, double depositoGarantia, 
                              Propietario propietario, String estado) {
        Vivienda v = buscarPorId(id);
        if (v == null) {
            return false;
        }
        v.setDescripcion(descripcion);
        v.setDireccion(direccion);
        v.setMtsConstrucc(mtsConstrucc);
        v.setMtsLote(mtsLote);
        v.setTipoConstruccion(tipoConstruccion);
        v.setCochera(cochera);
        v.setCantHabitac(cantHabitac);
        v.setCantBanios(cantBanios);
        v.setCarretera(carretera);
        v.setPrecioBase(precioBase);
        v.setDepositoGarantia(depositoGarantia);
        v.setPropietario(propietario);
        v.setEstado(estado);
        return true;
    }

    /**
     * Metodo para eliminar
     *
     * @param id una cadena de texto
     *
     * @return un valor booleano
     */
    public boolean eliminar(String id) {
        Vivienda v = buscarPorId(id);
        if (v == null) {
            return false;
        }
        listaViviendas.remove(v);
        return true;
    }

    /**
     * Metodo para mostrar todos
     *
     * @return una lista
     */
    public ArrayList<Vivienda> mostrarTodos() {
        return listaViviendas;
    }
}
