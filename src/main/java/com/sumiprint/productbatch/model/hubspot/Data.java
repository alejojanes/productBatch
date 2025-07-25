package com.sumiprint.productbatch.model.hubspot;

public class Data {

    private Item properties;

    public Item getProperties() {
        return properties;
    }

    public void setProperties(Item properties) {
        this.properties = properties;
    }

    @Override
    public String toString() {
        return "{" +
                "\"properties\":" + properties +
                '}';
    }
}
