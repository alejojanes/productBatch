package com.sumiprint.productbatch.model.hubspot;

import java.math.BigDecimal;

public class Item {

    private String hs_sku;
    private String name;
    private String grupo;
    private String descripcion_grupo;
    private BigDecimal hs_price_cop;
    private BigDecimal hs_price_usd;
    private BigDecimal hs_price_mxn;
    private String propietario_sofsin;

    public String getHs_sku() {
        return hs_sku;
    }

    public void setHs_sku(String hs_sku) {
        this.hs_sku = hs_sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getDescripcion_grupo() {
        return descripcion_grupo;
    }

    public void setDescripcion_grupo(String descripcion_grupo) {
        this.descripcion_grupo = descripcion_grupo;
    }

    public BigDecimal getHs_price_cop() {
        return hs_price_cop;
    }

    public void setHs_price_cop(BigDecimal hs_price_cop) {
        this.hs_price_cop = hs_price_cop;
    }

    public BigDecimal getHs_price_usd() {
        return hs_price_usd;
    }

    public void setHs_price_usd(BigDecimal hs_price_usd) {
        this.hs_price_usd = hs_price_usd;
    }

    public BigDecimal getHs_price_mxn() {
        return hs_price_mxn;
    }

    public void setHs_price_mxn(BigDecimal hs_price_mxn) {
        this.hs_price_mxn = hs_price_mxn;
    }

    public String getPropietario_sofsin() {
        return propietario_sofsin;
    }

    public void setPropietario_sofsin(String propietario_sofsin) {
        this.propietario_sofsin = propietario_sofsin;
    }

    @Override
    public String toString() {
        return "Item{" +
                "hs_sku='" + hs_sku + '\'' +
                ", name='" + name + '\'' +
                ", grupo='" + grupo + '\'' +
                ", descripcion_grupo='" + descripcion_grupo + '\'' +
                ", hs_price_cop=" + hs_price_cop +
                ", hs_price_usd=" + hs_price_usd +
                ", hs_price_mxn=" + hs_price_mxn +
                ", propietario_sofsin=" + propietario_sofsin +
                '}';
    }
}
