package fesa.mariana.formulario_direccion.models;

public class DireccionModel {

    private String estado;
    private String municipio;
    private String colonia;
    private String calleNumero;
    private String referencia;

    public DireccionModel(String estado, String municipio, String colonia, String calleNumero, String referencia) {
        this.estado = estado;
        this.municipio = municipio;
        this.colonia = colonia;
        this.calleNumero = calleNumero;
        this.referencia = referencia;
    }

    public String getEstado() {
        return estado;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getColonia() {
        return colonia;
    }

    public String getCalleNumero() {
        return calleNumero;
    }

    public String getReferencia() {
        return referencia;
    }
}