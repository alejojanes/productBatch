package com.sumiprint.productbatch.model.mapper;

import com.sumiprint.productbatch.model.hubspot.Item;
import com.sumiprint.productbatch.model.sofsin.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(expression = "java(convertirAMayusculas(product.getItem()))", target = "hs_sku")
    @Mapping(expression = "java(convertirAMayusculas(product.getDescripcion()))", target = "name")
    @Mapping(expression = "java(convertirAMayusculas(product.getGrupo()))", target = "grupo")
    @Mapping(expression = "java(convertirAMayusculas(product.getDescripcionGrupo()))", target = "descripcion_grupo")
    @Mapping(expression = "java(product.getPrecioUnitario())", target = "hs_price_cop")
    @Mapping(expression = "java(product.getPrecioUnitario())", target = "hs_price_usd")
    @Mapping(expression = "java(product.getPrecioUnitario())", target = "hs_price_mxn")
    @Mapping(source = "propietario", target = "propietario_sofsin")
    Item fromTercero(Product product);


    default String convertirAMayusculas(String s) {
        if (s == null) {
            return null;
        }
        return s.toUpperCase();
    }
}
