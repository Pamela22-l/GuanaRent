/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guanarent.modelo;

/**
 *
 * @author User
 */

public class GestorGanancias {
    /**
     * Metodo para calcular ganancia mensual
     *
     * @param mes un numero entero
     * @param anio un numero entero
     * @param gestorAlq un valor de tipo GestorAlquileres
     * @param gestorMens un valor de tipo GestorMensualidades
     *
     * @return un numero decimal
     */
    public double calcularGananciaMensual(int mes, int anio, GestorAlquileres gestorAlq, 
                                           GestorMensualidades gestorMens) {
        double ganancia = 0.0;

        // Ganancia por depósitos de garantía (contratos firmados ese mes/año)
        for (Alquileres a : gestorAlq.mostrarTodos()) {
            if (a.getFechContrato().getMonthValue() == mes && a.getFechContrato().getYear() == anio) {
                ganancia += a.getDepositoGarantia() * 0.5;
            }
        }

        // Ganancia por 7% de cada mensualidad de ese mes/año
        for (Mensualidades m : gestorMens.mostrarTodos()) {
            if (m.getMesCobro() == mes && m.getAnioActual() == anio) {
                ganancia += m.getMontoMes() * 0.07;
            }
        }

        return ganancia;
    }
    /**
     * Metodo para calcular ganancia anual
     *
     * @param anio un numero entero
     * @param gestorAlq un valor de tipo GestorAlquileres
     * @param gestorMens un valor de tipo GestorMensualidades
     *
     * @return un numero decimal
     */
    public double calcularGananciaAnual(int anio, GestorAlquileres gestorAlq, 
                                         GestorMensualidades gestorMens) {
        double ganancia = 0.0;

        // Ganancia por depósitos de garantía (contratos firmados ese año)
        for (Alquileres a : gestorAlq.mostrarTodos()) {
            if (a.getFechContrato().getYear() == anio) {
                ganancia += a.getDepositoGarantia() * 0.5;
            }
        }

        // Ganancia por 7% de cada mensualidad de ese año (los 12 meses)
        for (Mensualidades m : gestorMens.mostrarTodos()) {
            if (m.getAnioActual() == anio) {
                ganancia += m.getMontoMes() * 0.07;
            }
        }

        return ganancia;
    }
}
