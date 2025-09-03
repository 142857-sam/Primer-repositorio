public class Anestesia extends Medicamento{
    
    protected int edadMinima;

    public Anestesia(String compuesto, String marca, String nombre, int cantidadMg, double concentracion, int edadMinima){

        super(compuesto, marca, concentracion, nombre, cantidadMg);
        this.edadMinima = edadMinima;

    }

    public void info(){

        System.out.println(compuesto + marca + concentracion + nombre + cantidadMg + edadMinima);

    }

    
}
