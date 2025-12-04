import java.util.Date;

public class Envio {
    private Date fechaSalida;
    private String estado;


    public Envio(Date fechaSalida, String estado) {
        this.fechaSalida = fechaSalida;
        this.estado = estado;
    }


    public Date getFechaSalida() {
        return fechaSalida;
    }


    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }


    public String getEstado() {
        return estado;
    }


    public void setEstado(String estado) {
        this.estado = estado;
    }


}
