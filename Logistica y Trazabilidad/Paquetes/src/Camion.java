public class Camion extends Vehiculo {
    private String tipoCombustible;

    public Camion(String matricula, int capacidadCarga, String tipoCombustible) {
        super(matricula, capacidadCarga);
        this.tipoCombustible = tipoCombustible;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

}
