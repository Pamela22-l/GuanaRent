/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guanarent.modelo;

/**
 *
 * @author User
 */
public class Vivienda {
    /** Atributo que almacena id vivienda */
    private String idVivienda;
    /** Atributo que almacena descripcion */
    private String descripcion;
    /** Atributo que almacena direccion */
    private String direccion;
    /** Atributo que almacena mts construcc */
    private double mtsConstrucc;
    /** Atributo que almacena mts lote */
    private double mtsLote;
    /** Atributo que almacena tipo construccion */
    private String tipoConstruccion;
    /** Atributo que almacena cochera */
    private boolean cochera;
    /** Atributo que almacena cant habitac */
    private int cantHabitac;
    /** Atributo que almacena cant banios */
    private double cantBanios;
    /** Atributo que almacena carretera */
    private String carretera;
    /** Atributo que almacena precio base */
    private double precioBase;
    /** Atributo que almacena deposito garantia */
    private double depositoGarantia;
    /** Atributo que almacena propietario */
    private Propietario propietario;
    /** Atributo que almacena estado */
    private String estado;
    
    /**
     * Constructor que crea un objeto Vivienda con los datos indicados
     *
     * @param idVivienda una cadena de texto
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
     */
    public Vivienda(String idVivienda, String descripcion, String direccion, double mtsConstrucc,
               double mtsLote, String tipoConstruccion, boolean cochera, int cantHabitac,
                     double cantBanios, String carretera, double precioBase, double depositoGarantia,
                     Propietario propietario, String estado) {
    this.idVivienda = idVivienda;
    this.descripcion = descripcion;
    this.direccion = direccion;
    this.mtsConstrucc = mtsConstrucc;
    this.mtsLote = mtsLote;
    this.tipoConstruccion = tipoConstruccion;
    this.cochera = cochera;
    this.cantHabitac = cantHabitac;
    this.cantBanios = cantBanios;
    this.carretera = carretera;
    this.precioBase = precioBase;
    this.depositoGarantia = depositoGarantia;
    this.propietario = propietario;
    this.estado = estado;
    }

    /**
     * Devuelve una cadena de texto con el valor de id vivienda
     *
     * @return id vivienda
     */
    public String getIdVivienda() {
        return idVivienda;
    }

    /**
     * Cambia el valor de id vivienda
     *
     * @param idVivienda nuevo valor de id vivienda
     */
    public void setIdVivienda(String idVivienda) {
        this.idVivienda = idVivienda;
    }

    /**
     * Devuelve una cadena de texto con el valor de descripcion
     *
     * @return descripcion
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Cambia el valor de descripcion
     *
     * @param descripcion nuevo valor de descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
     * Devuelve un numero decimal con el valor de mts construcc
     *
     * @return mts construcc
     */
    public double getMtsConstrucc() {
        return mtsConstrucc;
    }

    /**
     * Cambia el valor de mts construcc
     *
     * @param mtsConstrucc nuevo valor de mts construcc
     */
    public void setMtsConstrucc(double mtsConstrucc) {
        this.mtsConstrucc = mtsConstrucc;
    }

    /**
     * Devuelve un numero decimal con el valor de mts lote
     *
     * @return mts lote
     */
    public double getMtsLote() {
        return mtsLote;
    }

    /**
     * Cambia el valor de mts lote
     *
     * @param mtsLote nuevo valor de mts lote
     */
    public void setMtsLote(double mtsLote) {
        this.mtsLote = mtsLote;
    }

    /**
     * Devuelve una cadena de texto con el valor de tipo construccion
     *
     * @return tipo construccion
     */
    public String getTipoConstruccion() {
        return tipoConstruccion;
    }

    /**
     * Cambia el valor de tipo construccion
     *
     * @param tipoConstruccion nuevo valor de tipo construccion
     */
    public void setTipoConstruccion(String tipoConstruccion) {
        this.tipoConstruccion = tipoConstruccion;
    }

    /**
     * Indica si cochera
     *
     * @return true si cochera, false en caso contrario
     */
    public boolean isCochera() {
        return cochera;
    }

    /**
     * Cambia el valor de cochera
     *
     * @param cochera nuevo valor de cochera
     */
    public void setCochera(boolean cochera) {
        this.cochera = cochera;
    }

    /**
     * Devuelve un numero entero con el valor de cant habitac
     *
     * @return cant habitac
     */
    public int getCantHabitac() {
        return cantHabitac;
    }

    /**
     * Cambia el valor de cant habitac
     *
     * @param cantHabitac nuevo valor de cant habitac
     */
    public void setCantHabitac(int cantHabitac) {
        this.cantHabitac = cantHabitac;
    }

    /**
     * Devuelve un numero decimal con el valor de cant banios
     *
     * @return cant banios
     */
    public double getCantBanios() {
    return cantBanios;
}

    /**
     * Cambia el valor de cant banios
     *
     * @param cantBanios nuevo valor de cant banios
     */
    public void setCantBanios(double cantBanios) {
    this.cantBanios = cantBanios;
    }

    /**
     * Devuelve una cadena de texto con el valor de carretera
     *
     * @return carretera
     */
    public String getCarretera() {
        return carretera;
    }

    /**
     * Cambia el valor de carretera
     *
     * @param carretera nuevo valor de carretera
     */
    public void setCarretera(String carretera) {
        this.carretera = carretera;
    }

    /**
     * Devuelve un numero decimal con el valor de precio base
     *
     * @return precio base
     */
    public double getPrecioBase() {
        return precioBase;
    }

    /**
     * Cambia el valor de precio base
     *
     * @param precioBase nuevo valor de precio base
     */
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    /**
     * Devuelve un numero decimal con el valor de deposito garantia
     *
     * @return deposito garantia
     */
    public double getDepositoGarantia() {
        return depositoGarantia;
    }

    /**
     * Cambia el valor de deposito garantia
     *
     * @param depositoGarantia nuevo valor de deposito garantia
     */
    public void setDepositoGarantia(double depositoGarantia) {
        this.depositoGarantia = depositoGarantia;
    }

    /**
     * Devuelve un valor de tipo Propietario con el valor de propietario
     *
     * @return propietario
     */
    public Propietario getPropietario() {
        return propietario;
    }

    /**
     * Cambia el valor de propietario
     *
     * @param propietario nuevo valor de propietario
     */
    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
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
        return "Vivienda{" + "idVivienda=" + idVivienda + ", descripcion=" + descripcion 
                + ", direccion=" + direccion + ", tipoConstruccion=" + tipoConstruccion 
                + ", precioBase=" + precioBase + ", propietario=" + propietario.getNomPropiet() 
                + ", estado=" + estado + '}';
    }
}
