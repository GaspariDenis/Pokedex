package org.example.vo;

public class TipoAPI {
    public String name;
    public String Url;

    public TipoAPI(String name, String Url) {
        this.name = name;
        this.Url = Url;
    }

    @Override
    public String toString() {
        return name;
    }
}

