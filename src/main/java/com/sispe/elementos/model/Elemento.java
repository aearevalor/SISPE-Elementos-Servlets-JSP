package com.sispe.elementos.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Representa la entidad de dominio Elemento en el inventario de SISPE.
 * Cumple con la especificación JavaBean para interoperabilidad con JSP.
 */
public class Elemento implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idElemento;
    private String codigo;
    private String nombre;
    private String categoria;
    private String estado;
    private BigDecimal valorEstimado;
    private Timestamp fechaRegistro;

    public Elemento() {
    }

    public Elemento(int idElemento, String codigo, String nombre, String categoria, String estado, BigDecimal valorEstimado, Timestamp fechaRegistro) {
        this.idElemento = idElemento;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
        this.fechaRegistro = fechaRegistro;
    }

    public Elemento(String codigo, String nombre, String categoria, String estado, BigDecimal valorEstimado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
    }

    public int getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(int idElemento) {
        this.idElemento = idElemento;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(BigDecimal valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}

