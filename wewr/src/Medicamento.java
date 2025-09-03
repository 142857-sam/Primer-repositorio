public class Medicamento {

    protected String compuesto; 
    protected String marca; 
    protected double concentracion; 
    protected String nombre; 
    protected int cantidadMg; 


    public Medicamento() {
    }


    public Medicamento(String compuesto, String marca, double concentracion, String nombre, int cantidadMg) {
        this.compuesto = compuesto;
        this.marca = marca;
        this.concentracion = concentracion;
        this.nombre = nombre;
        this.cantidadMg = cantidadMg;
    }


    public String getCompuesto() {
        return this.compuesto;
    }

    public void setCompuesto(String compuesto) {
        this.compuesto = compuesto;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getConcentracion() {
        return this.concentracion;
    }

    public void setConcentracion(double concentracion) {
        this.concentracion = concentracion;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidadMg() {
        return this.cantidadMg;
    }

    public void setCantidadMg(int cantidadMg) {
        this.cantidadMg = cantidadMg;
    }

    
}
