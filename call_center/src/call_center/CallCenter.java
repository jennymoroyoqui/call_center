package call_center;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class CallCenter {
private Cola<Llamada> colaDeLlamadas; 
    private double tiempoTotal;
    private LinkedList<Integer> puntuaciones;

    public CallCenter() {
        this.colaDeLlamadas = new Cola<>(); 
        this.tiempoTotal = 0.0;
        this.puntuaciones = new LinkedList<>();
    }

    public void recibirLlamada(Llamada llamada) {
        if (llamada.getTipo() == Llamada.Tipo.NORMAL) {
            colaDeLlamadas.enqueue(llamada);
            System.out.println("Llamada normal recibida y encolada al final: " + llamada.getCliente());
        } else {
            colaDeLlamadas.enqueuePrioritario(llamada);
            System.out.println("Llamada prioritaria recibida y encolada al inicio: " + llamada.getCliente());
        }
    }

    public Llamada atenderLlamada() {
        try {
            Llamada llamadaAtendida = colaDeLlamadas.dequeue();
            tiempoTotal += llamadaAtendida.getDuracion();
            int puntuacion = llamadaAtendida.obtenerPuntuacion();
            puntuaciones.add(puntuacion);
            System.out.println("Atendiendo llamada de " + llamadaAtendida.getCliente() 
                + " [" + llamadaAtendida.getTipo() + "]"
                + ". Duracion: " + llamadaAtendida.getDuracion() + "s, Puntuacion: " + puntuacion);
            return llamadaAtendida;
        } catch (NoSuchElementException e) {
            System.out.println("No hay llamadas pendientes para atender.");
            return null;
        }
    }

    public void cancelarUltimaLlamada() {
        try {
            Llamada llamadaCancelada = colaDeLlamadas.dequeueUltimo();
            System.out.println("Llamada de " + llamadaCancelada.getCliente() + " cancelada ultima de la cola.");
        } catch (NoSuchElementException e) {
            System.out.println("No hay llamadas pendientes para cancelar.");
        }
    }

    public void mostrarCola() {
        if (colaDeLlamadas.empty()) {
            System.out.println("La cola de llamadas esta vacia.");
            return;
        }
        System.out.println("\n--- Llamadas Pendientes ---");
        for (Llamada llamada : colaDeLlamadas.getElementos()) {
            System.out.println("  - Cliente: " + llamada.getCliente() + " [" + llamada.getTipo() + "], Duracion estimada: " + llamada.getDuracion() + "s");
        }
        System.out.println("---------------------------\n");
    }

    public double tiempoTotalPendiente() {
        double totalPendiente = 0.0;
        for (Llamada llamada : colaDeLlamadas.getElementos()) {
            totalPendiente += llamada.getDuracion();
        }
        return totalPendiente;
    }

    public int llamadasPendientes() {
        return colaDeLlamadas.size();
    }

    public void atenderTodas() {
        System.out.println("\n--- Atendiendo Todas las Llamadas ---");
        while (!colaDeLlamadas.empty()) {
            atenderLlamada();
        }
        System.out.println("--- Todas las llamadas han sido atendidas ---\n");
    }

    public double obtenerPromedioPuntuacion() {
        if (puntuaciones.isEmpty()) {
            return 0.0;
        }
        int sumaPuntuaciones = 0;
        for (int puntuacion : puntuaciones) {
            sumaPuntuaciones += puntuacion;
        }
        return (double) sumaPuntuaciones / puntuaciones.size();
    }

    public double getTiempoTotalAtendido() {
        return tiempoTotal;
    }
}
