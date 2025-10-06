package call_center;

import java.util.Random;


public class Llamada {
    enum Tipo {
        NORMAL,
        PRIORITARIA
    }
    private int id;
    private String cliente;
    private Tipo tipo;
    private double duracion;
    public Llamada(int id, String cliente, Tipo tipo, double duracion) {
        this.id = id;
        this.cliente = cliente;
        this.tipo = tipo;
        this.duracion = duracion;
    }
    
    public int getId() {
        return id;
    }
    public String getCliente() {
        return cliente;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public double getDuracion() {
        return duracion;
    }

    public int obtenerPuntuacion() {
        Random random = new Random();
        return random.nextInt(10) + 1; 
    }
    @Override
    public String toString() {
        return "Llamada [ID: " + id + ", Cliente: " + cliente + ", Tipo: " + tipo + ", Duracion: " + duracion + "s]";
    }
    
}
