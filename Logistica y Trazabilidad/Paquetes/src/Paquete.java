public class Paquete {
    private int codigoSeguimiento;
    private int peso;
    private String dimension;
    private String estado;

    public Paquete(int codigoSeguimiento, int peso, String dimension, String estado){
        this.codigoSeguimiento = codigoSeguimiento;
        this.peso = peso;
        this.dimension = dimension;
        this.estado = estado;
    }

    public int getCodigoSeguimiento() {
        return codigoSeguimiento;
    }

    public void setCodigoSeguimiento(int codigoSeguimiento) {
        this.codigoSeguimiento = codigoSeguimiento;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
 