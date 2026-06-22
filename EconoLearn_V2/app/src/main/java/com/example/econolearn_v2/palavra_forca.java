
package com.example.econolearn_v2;

public class palavra_forca {

    private String palavra;
    private String dica;

    public palavra_forca(String palavra, String dica) {
        this.palavra = palavra;
        this.dica = dica;
    }

    public String getPalavra() {
        return palavra;
    }

    public String getDica() {
        return dica;
    }
}