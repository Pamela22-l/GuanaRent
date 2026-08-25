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

public class GestorMensualidades {
    /** Atributo que almacena lista mensualidades */
    private ArrayList<Mensualidades> listaMensualidades;

    /**
     * Constructor que crea un objeto GestorMensualidades con los datos indicados
     */
    public GestorMensualidades() {
        this.listaMensualidades = new ArrayList<>();
    }

    /**
     * Metodo para obtener descuento por mes
     *
     * @param mes un numero entero
     *
     * @return un numero decimal
     */
    public double obtenerDescuentoPorMes(int mes) {
        // Baja: Agosto(8), Setiembre(9), Octubre(10) -> 10%
        if (mes == 8 || mes == 9 || mes == 10) {
            return 10.0;
        }
        // Media: Marzo(3) a Julio(7) -> 5%
        if (mes >= 3 && mes <= 7) {
            return 5.0;
        }
        // Alta: Noviembre(11), Diciembre(12), Enero(1), Febrero(2) -> 0%
        return 0.0;
    }
        /**
         * Metodo para verificar si existe mensualidad
         *
         * @return un valor booleano
         */
        public boolean existeMensualidad(int numAlquiler, int mes, int anio) {
        for (Mensualidades m : listaMensualidades) {
            if (m.getNumAlquiler() == numAlquiler && m.getMesCobro() == mes 
                    && m.getAnioActual() == anio) {
                return true;
            }
        }
        return false;
    }

    /**
     * Metodo para generar siguiente consecutivo
     *
     * @return un numero entero
     */
    public int generarSiguienteConsecutivo() {
        int max = 0;
        for (Mensualidades m : listaMensualidades) {
            if (m.getConsecutivo() > max) {
                max = m.getConsecutivo();
            }
        }
        return max + 1;
    }
        /**
         * Metodo para generar mensualidades
         *
         * @param mes un numero entero
         * @param anio un numero entero
         * @param gestorAlq un valor de tipo GestorAlquileres
         * @param gestorInq un valor de tipo GestorInquilinos
         *
         * @return una cadena de texto
         */
        public String generarMensualidades(int mes, int anio, GestorAlquileres gestorAlq, 
                                        GestorInquilinos gestorInq) {
        java.time.LocalDate fechaActual = java.time.LocalDate.now();
        java.time.LocalDate fechaSolicitada = java.time.LocalDate.of(anio, mes, 1);
        java.time.LocalDate primerDiaMesActual = java.time.LocalDate.of(fechaActual.getYear(), 
                                                                          fechaActual.getMonthValue(), 1);

        if (fechaSolicitada.isBefore(primerDiaMesActual)) {
            return "No se puede generar para una fecha anterior a la actual.";
        }

        double porcentajeDescuento = obtenerDescuentoPorMes(mes);
        int cantidadGeneradas = 0;

        for (Alquileres a : gestorAlq.mostrarTodos()) {
            if (!a.getEstado().equals("Vigente")) {
                continue; // solo se generan para alquileres vigentes
            }
            if (existeMensualidad(a.getNumAlquiler(), mes, anio)) {
                continue; // ya existe esa mensualidad, no se duplica
            }

            Inquilino inq = gestorInq.buscarPorCedula(a.getCedInquilino());
            String nombreInquilino = (inq != null) ? inq.getNomInqui() : "Desconocido";

            double montoConDescuento = a.getPrecioAlquiler() - (a.getPrecioAlquiler() * porcentajeDescuento / 100);

            Mensualidades m = new Mensualidades(generarSiguienteConsecutivo(), a.getNumAlquiler(), 
                                                 java.time.LocalDate.now(), nombreInquilino, 
                                                 mes, anio, porcentajeDescuento, montoConDescuento, 
                                                 "Pendiente");
            listaMensualidades.add(m);
            cantidadGeneradas++;
        }

        if (cantidadGeneradas == 0) {
            return "No se generaron mensualidades (no hay alquileres vigentes pendientes para ese mes/año).";
        }
        return "Se generaron " + cantidadGeneradas + " mensualidad(es) correctamente.";
    }

    /**
     * Metodo para mostrar todos
     *
     * @return una lista
     */
    public ArrayList<Mensualidades> mostrarTodos() {
        return listaMensualidades;
    }
    /**
     * Metodo para buscar por mes anio
     *
     * @param mes un numero entero
     * @param anio un numero entero
     *
     * @return una lista
     */
    public ArrayList<Mensualidades> buscarPorMesAnio(int mes, int anio) {
    ArrayList<Mensualidades> resultado = new ArrayList<>();
    for (Mensualidades m : listaMensualidades) {
        if (m.getMesCobro() == mes && m.getAnioActual() == anio) {
            resultado.add(m);
        }
    }
    return resultado;
}
    /**
     * Metodo para filtrar por inquilino
     *
     * @param nombre una cadena de texto
     *
     * @return una lista
     */
    public ArrayList<Mensualidades> filtrarPorInquilino(String nombre) {
    ArrayList<Mensualidades> resultado = new ArrayList<>();
    for (Mensualidades m : listaMensualidades) {
        if (m.getNomInquilino().toLowerCase().contains(nombre.toLowerCase())) {
            resultado.add(m);
        }
    }
    return resultado;
}

/**
 * Metodo para filtrar por mes
 *
 * @param mes un numero entero
 *
 * @return una lista
 */
public ArrayList<Mensualidades> filtrarPorMes(int mes) {
    ArrayList<Mensualidades> resultado = new ArrayList<>();
    for (Mensualidades m : listaMensualidades) {
        if (m.getMesCobro() == mes) {
            resultado.add(m);
        }
    }
    return resultado;
}

/**
 * Metodo para filtrar por anio
 *
 * @param anio un numero entero
 *
 * @return una lista
 */
public ArrayList<Mensualidades> filtrarPorAnio(int anio) {
    ArrayList<Mensualidades> resultado = new ArrayList<>();
    for (Mensualidades m : listaMensualidades) {
        if (m.getAnioActual() == anio) {
            resultado.add(m);
        }
    }
    return resultado;
}
}
