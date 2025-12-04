public class Dron extends Vehiculo {
    private int autonomiaVuelo;

    public Dron(String matricula, int capacidadCarga, int autonomiaVuelo) {
        super(matricula, capacidadCarga);
        this.autonomiaVuelo = autonomiaVuelo;
    }

    public int getAutonomiaVuelo() {
        return autonomiaVuelo;
    }

    public void setAutonomiaVuelo(int autonomiaVuelo) {
        this.autonomiaVuelo = autonomiaVuelo;
    }
}
