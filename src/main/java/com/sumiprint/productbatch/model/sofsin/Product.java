package com.sumiprint.productbatch.model.sofsin;

import java.math.BigDecimal;

public class Product {

    private Long id;
    private String item;
    private String descripcion;
    private String grupo;
    private String descripcionGrupo;
    private BigDecimal precioUnitario;
    private String fechacreacion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getDescripcionGrupo() {
        return descripcionGrupo;
    }

    public void setDescripcionGrupo(String descripcionGrupo) {
        this.descripcionGrupo = descripcionGrupo;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getFechacreacion() {
        return fechacreacion;
    }

    public void setFechacreacion(String fechacreacion) {
        this.fechacreacion = fechacreacion;
    }

    @Override
    public String toString() {
        return "{" +
                "item='" + item + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", grupo='" + grupo + '\'' +
                ", descripcionGrupo='" + descripcionGrupo + '\'' +
                ", precioUnitario=" + precioUnitario +
                ", fechacreacion=" + fechacreacion +
                '}';
    }
}
