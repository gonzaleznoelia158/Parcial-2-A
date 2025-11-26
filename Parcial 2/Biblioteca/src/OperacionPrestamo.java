public class OperacionPrestamo {
    private String usuario;
    private String fecha;

    public OperacionPrestamo(String usuario, String fecha) {
        this.usuario = usuario;
        this.fecha = fecha;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Préstamo a: " + usuario + " en fecha: " + fecha;
    }
}
