package call_center;

public class Call_centerApp {

    public static void main(String[] args) {

        System.out.println("Iniciando la simulacion del call center...\n");
      
 CallCenter miCallCenter = new CallCenter();       
  
 Llamada llamada1 = new Llamada (1,"Royer Gil", Llamada.Tipo.NORMAL, 120.5);
 Llamada llamada2 = new Llamada (2,"Azul Jusaino", Llamada.Tipo.PRIORITARIA, 60.0);
 Llamada llamada3 = new Llamada (3,"Juan Perez", Llamada.Tipo.NORMAL, 180.2);
 Llamada llamada4 = new Llamada (4,"Pedro Soto", Llamada.Tipo.NORMAL, 90.7);
 Llamada llamada5 = new Llamada (5,"Jin Min", Llamada.Tipo.PRIORITARIA, 45.3);
 
 miCallCenter.recibirLlamada(llamada1);
 miCallCenter.recibirLlamada(llamada2);
 miCallCenter.recibirLlamada(llamada3);
 miCallCenter.recibirLlamada(llamada4);
 miCallCenter.recibirLlamada(llamada5);
 
        miCallCenter.mostrarCola();
        System.out.println("Llamadas pendientes: " + miCallCenter.llamadasPendientes());
        System.out.println("Tiempo total pendiente: " + miCallCenter.tiempoTotalPendiente() + "s\n");
       
        System.out.println("--- Cancelando la ultima llamada ---");
        miCallCenter.cancelarUltimaLlamada();
        miCallCenter.mostrarCola();
        
        System.out.println("--- Atendiendo la primera llamada ---");
        miCallCenter.atenderLlamada();
        System.out.println("Promedio de puntuacion hasta ahora: " + miCallCenter.obtenerPromedioPuntuacion() + "\n");
        
        System.out.println("--- Atendiendo todas las llamadas restantes ---");
        miCallCenter.atenderTodas();
      
        miCallCenter.mostrarCola();
        System.out.println("Llamadas pendientes: " + miCallCenter.llamadasPendientes());
        System.out.println("Tiempo total pendiente: " + miCallCenter.tiempoTotalPendiente() + "s");
        System.out.println("Tiempo total atendido al final: " + miCallCenter.getTiempoTotalAtendido() + "s");
        System.out.println("Promedio final de puntuacion: " + miCallCenter.obtenerPromedioPuntuacion());
        System.out.println("\nSimulacion del Call Center finalizada.");
    }
}