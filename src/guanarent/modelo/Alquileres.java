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

/**
 * Clase modelo que representa un alquiler dentro del sistema GuanaRent
 * Guarda los datos del contrato como el numero de alquiler, la fecha, la
 * cantidad de meses, los inquilinos, el deposito y el precio del alquiler
 */
public class Alquileres {
    /** Numero identificador del alquiler */
    private int numAlquiler;
    /** Fecha en la que se firma el contrato */
    private LocalDate fechContrato;
    /** Cantidad de meses que dura el contrato */
    private int cantMeses;
    /** Cantidad de adultos que van a vivir en la vivienda */
    private int numAdultos;
    /** Cantidad de ninos que van a vivir en la vivienda */
    private int numNinos;
    /** Monto del deposito de garantia del alquiler */
    private double depositoGarantia;
    /** Precio mensual del alquiler */
    private double precioAlquiler;
    /** Porcentaje de incremento anual que se le aplica al alquiler */
    private double porcIncremAnual;
    /** Cedula del inquilino asociado a este alquiler */
    private String cedInquilino;
    /** Identificador de la vivienda que se esta alquilando */
    private String idVivienda;
    /** Estado actual del alquiler (por ejemplo activo o finalizado) */
    private String estado;
    
/**
 * Constructor que crea un alquiler con todos sus datos
 *
 * @param numAlquiler numero del alquiler
 * @param fechContrato fecha del contrato
 * @param cantMeses cantidad de meses del contrato
 * @param numAdultos cantidad de adultos
 * @param numNinos cantidad de ninos
 * @param depositoGarantia monto del deposito de garantia
 * @param precioAlquiler precio mensual del alquiler
 * @param porcIncremAnual porcentaje de incremento anual
 * @param cedInquilino cedula del inquilino
 * @param idVivienda identificador de la vivienda
 * @param estado estado del alquiler
 */
public Alquileres(int numAlquiler, LocalDate fechContrato, int cantMeses, int numAdultos,
                       int numNinos, double depositoGarantia, double precioAlquiler, 
                       double porcIncremAnual, String cedInquilino, String idVivienda, String estado) {
    this.numAlquiler = numAlquiler;
    this.fechContrato = fechContrato;
    this.cantMeses = cantMeses;
    this.numAdultos = numAdultos;
    this.numNinos = numNinos;
    this.depositoGarantia = depositoGarantia;
    this.precioAlquiler = precioAlquiler;
    this.porcIncremAnual = porcIncremAnual;
    this.cedInquilino = cedInquilino;
    this.idVivienda = idVivienda;
    this.estado = estado;
    }

    /**
     * Devuelve el numero del alquiler
     *
     * @return numero del alquiler
     */
    public int getNumAlquiler() {
        return numAlquiler;
    }

    /**
     * Cambia el numero del alquiler
     *
     * @param numAlquiler nuevo numero del alquiler
     */
    public void setNumAlquiler(int numAlquiler) {
        this.numAlquiler = numAlquiler;
    }

    /**
     * Devuelve la fecha del contrato
     *
     * @return fecha del contrato
     */
    public LocalDate getFechContrato() {
        return fechContrato;
    }

    /**
     * Cambia la fecha del contrato
     *
     * @param fechContrato nueva fecha del contrato
     */
    public void setFechContrato(LocalDate fechContrato) {
        this.fechContrato = fechContrato;
    }

    /**
     * Devuelve la cantidad de meses del contrato
     *
     * @return cantidad de meses
     */
    public int getCantMeses() {
        return cantMeses;
    }

    /**
     * Cambia la cantidad de meses del contrato
     *
     * @param cantMeses nueva cantidad de meses
     */
    public void setCantMeses(int cantMeses) {
        this.cantMeses = cantMeses;
    }

    /**
     * Devuelve la cantidad de adultos que viven en la vivienda
     *
     * @return cantidad de adultos
     */
    public int getNumAdultos() {
        return numAdultos;
    }

    /**
     * Cambia la cantidad de adultos que viven en la vivienda
     *
     * @param numAdultos nueva cantidad de adultos
     */
    public void setNumAdultos(int numAdultos) {
        this.numAdultos = numAdultos;
    }

    /**
     * Devuelve la cantidad de ninos que viven en la vivienda
     *
     * @return cantidad de ninos
     */
    public int getNumNinos() {
        return numNinos;
    }

    /**
     * Cambia la cantidad de ninos que viven en la vivienda
     *
     * @param numNinos nueva cantidad de ninos
     */
    public void setNumNinos(int numNinos) {
        this.numNinos = numNinos;
    }

    /**
     * Devuelve el monto del deposito de garantia
     *
     * @return monto del deposito de garantia
     */
    public double getDepositoGarantia() {
        return depositoGarantia;
    }

    /**
     * Cambia el monto del deposito de garantia
     *
     * @param depositoGarantia nuevo monto del deposito
     */
    public void setDepositoGarantia(double depositoGarantia) {
        this.depositoGarantia = depositoGarantia;
    }

    /**
     * Devuelve el precio mensual del alquiler
     *
     * @return precio del alquiler
     */
    public double getPrecioAlquiler() {
        return precioAlquiler;
    }

    /**
     * Cambia el precio mensual del alquiler
     *
     * @param precioAlquiler nuevo precio del alquiler
     */
    public void setPrecioAlquiler(double precioAlquiler) {
        this.precioAlquiler = precioAlquiler;
    }

    /**
     * Devuelve el porcentaje de incremento anual del alquiler
     *
     * @return porcentaje de incremento anual
     */
    public double getPorcIncremAnual() {
        return porcIncremAnual;
    }

    /**
     * Cambia el porcentaje de incremento anual del alquiler
     *
     * @param porcIncremAnual nuevo porcentaje de incremento anual
     */
    public void setPorcIncremAnual(double porcIncremAnual) {
        this.porcIncremAnual = porcIncremAnual;
    }

    /**
     * Devuelve la cedula del inquilino asociado al alquiler
     *
     * @return cedula del inquilino
     */
    public String getCedInquilino() {
        return cedInquilino;
    }

    /**
     * Cambia la cedula del inquilino asociado al alquiler
     *
     * @param cedInquilino nueva cedula del inquilino
     */
    public void setCedInquilino(String cedInquilino) {
        this.cedInquilino = cedInquilino;
    }

    /**
     * Devuelve el identificador de la vivienda alquilada
     *
     * @return identificador de la vivienda
     */
    public String getIdVivienda() {
        return idVivienda;
    }

    /**
     * Cambia el identificador de la vivienda alquilada
     *
     * @param idVivienda nuevo identificador de la vivienda
     */
    public void setIdVivienda(String idVivienda) {
        this.idVivienda = idVivienda;
    }

    /**
     * Devuelve el estado actual del alquiler
     *
     * @return estado del alquiler
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Cambia el estado actual del alquiler
     *
     * @param estado nuevo estado del alquiler
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Devuelve una representacion en texto del alquiler con sus datos
     * principales, se usa sobre todo para mostrar o depurar informacion
     *
     * @return texto con los datos del alquiler
     */
    @Override
    public String toString() {
        return "Alquileres{" + "numAlquiler=" + numAlquiler + ", fechContrato=" + fechContrato 
                + ", cantMeses=" + cantMeses + ", precioAlquiler=" + precioAlquiler 
                + ", cedInquilino=" + cedInquilino + ", idVivienda=" + idVivienda 
                + ", estado=" + estado + '}';
    }
}
