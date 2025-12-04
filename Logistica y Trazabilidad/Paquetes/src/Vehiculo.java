public abstract class Vehiculo {
    protected  String matricula;
    protected  int capacidadCarga;

    public Vehiculo(String matricula, int capacidadCarga){
        this.matricula = matricula;
        this.capacidadCarga = capacidadCarga;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehiculo{");
        sb.append("matricula=").append(matricula);
        sb.append(", capacidadCarga=").append(capacidadCarga);
        sb.append('}');
        return sb.toString();
    }

    

}
