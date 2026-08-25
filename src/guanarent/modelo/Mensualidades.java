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

public class Mensualidades {
    /** Atributo que almacena consecutivo */
    private int consecutivo;
    /** Atributo que almacena num alquiler */
    private int numAlquiler;
    /** Atributo que almacena fech creacion */
    private LocalDate fechCreacion;
    /** Atributo que almacena nom inquilino */
    private String nomInquilino;
    /** Atributo que almacena mes cobro */
    private int mesCobro;
    /** Atributo que almacena anio actual */
    private int anioActual;
    /** Atributo que almacena descuento */
    private double descuento;
    /** Atributo que almacena monto mes */
    private double montoMes;
    /** Atributo que almacena estado */
    private String estado; 
    
/**
 * Constructor que crea un objeto Mensualidades con los datos indicados
 *
 * @param consecutivo un numero entero
 * @param numAlquiler un numero entero
 * @param fechCreacion una fecha
 * @param nomInquilino una cadena de texto
 * @param mesCobro un numero entero
 * @param anioActual un numero entero
 * @param descuento un numero decimal
 * @param montoMes un numero decimal
 * @param estado una cadena de texto
 */
public Mensualidades(int consecutivo, int numAlquiler, LocalDate fechCreacion, 
         String nomInquilino, int mesCobro, int anioActual, 
         double descuento, double montoMes, String estado) {
    this.consecutivo = consecutivo;
    this.numAlquiler = numAlquiler;
    this.fechCreacion = fechCreacion;
    this.nomInquilino = nomInquilino;
    this.mesCobro = mesCobro;
    this.anioActual = anioActual;
    this.descuento = descuento;
    this.montoMes = montoMes;
    this.estado = estado;
    }

    /**
     * Devuelve un numero entero con el valor de consecutivo
     *
     * @return consecutivo
     */
    public int getConsecutivo() {
        return consecutivo;
    }

    /**
     * Cambia el valor de consecutivo
     *
     * @param consecutivo nuevo valor de consecutivo
     */
    public void setConsecutivo(int consecutivo) {
        this.consecutivo = consecutivo;
    }

    /**
     * Devuelve un numero entero con el valor de num alquiler
     *
     * @return num alquiler
     */
    public int getNumAlquiler() {
        return numAlquiler;
    }

    /**
     * Cambia el valor de num alquiler
     *
     * @param numAlquiler nuevo valor de num alquiler
     */
    public void setNumAlquiler(int numAlquiler) {
        this.numAlquiler = numAlquiler;
    }

    /**
     * Devuelve una fecha con el valor de fech creacion
     *
     * @return fech creacion
     */
    public LocalDate getFechCreacion() {
        return fechCreacion;
    }

    /**
     * Cambia el valor de fech creacion
     *
     * @param fechCreacion nuevo valor de fech creacion
     */
    public void setFechCreacion(LocalDate fechCreacion) {
        this.fechCreacion = fechCreacion;
    }

    /**
     * Devuelve una cadena de texto con el valor de nom inquilino
     *
     * @return nom inquilino
     */
    public String getNomInquilino() {
        return nomInquilino;
    }

    /**
     * Cambia el valor de nom inquilino
     *
     * @param nomInquilino nuevo valor de nom inquilino
     */
    public void setNomInquilino(String nomInquilino) {
        this.nomInquilino = nomInquilino;
    }

    /**
     * Devuelve un numero entero con el valor de mes cobro
     *
     * @return mes cobro
     */
    public int getMesCobro() {
        return mesCobro;
    }

    /**
     * Cambia el valor de mes cobro
     *
     * @param mesCobro nuevo valor de mes cobro
     */
    public void setMesCobro(int mesCobro) {
        this.mesCobro = mesCobro;
    }

    /**
     * Devuelve un numero entero con el valor de anio actual
     *
     * @return anio actual
     */
    public int getAnioActual() {
        return anioActual;
    }

    /**
     * Cambia el valor de anio actual
     *
     * @param anioActual nuevo valor de anio actual
     */
    public void setAnioActual(int anioActual) {
        this.anioActual = anioActual;
    }

    /**
     * Devuelve un numero decimal con el valor de descuento
     *
     * @return descuento
     */
    public double getDescuento() {
        return descuento;
    }

    /**
     * Cambia el valor de descuento
     *
     * @param descuento nuevo valor de descuento
     */
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    /**
     * Devuelve un numero decimal con el valor de monto mes
     *
     * @return monto mes
     */
    public double getMontoMes() {
        return montoMes;
    }

    /**
     * Cambia el valor de monto mes
     *
     * @param montoMes nuevo valor de monto mes
     */
    public void setMontoMes(double montoMes) {
        this.montoMes = montoMes;
    }

    /**
     * Devuelve una cadena de texto con el valor de estado
     *
     * @return estado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Cambia el valor de estado
     *
     * @param estado nuevo valor de estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
    @Override
    public String toString() {
        return "Mensualidades{" + "consecutivo=" + consecutivo + ", numAlquiler=" + numAlquiler 
                + ", fechCreacion=" + fechCreacion + ", nomInquilino=" + nomInquilino 
                + ", mesCobro=" + mesCobro + ", anioActual=" + anioActual 
                + ", descuento=" + descuento + ", montoMes=" + montoMes 
                + ", estado=" + estado + '}';
    }
}
