import java.util.*;
import java.util.concurrent.*;

class ConvertidorTemperatura implements Callable<Double> {
    double celsius;

    ConvertidorTemperatura(double celsius) {
        this.celsius = celsius;
    }

    @Override
    public Double call() {
        double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
        return fahrenheit;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Double> lista_celsius = new ArrayList<>();
        lista_celsius.add(0.0);
        lista_celsius.add(10.0);
        lista_celsius.add(20.0);
        lista_celsius.add(30.0);
        lista_celsius.add(40.0);
        lista_celsius.add(50.0);
        lista_celsius.add(100.0);

        ExecutorService ejecutor = Executors.newFixedThreadPool(2);

        ArrayList<Future<Double>> lista_futuros = new ArrayList<>();

        for (Double temperatura : lista_celsius) {
            ConvertidorTemperatura tarea = new ConvertidorTemperatura(temperatura);
            Future<Double> futuro = ejecutor.submit(tarea);
            lista_futuros.add(futuro);
        }

        System.out.println("Celsius a Fahrenheit: ");

        for (int i = 0; i < lista_celsius.size(); i++) {
            double celsius = lista_celsius.get(i);

            try {
                double fahrenheit = lista_futuros.get(i).get();
                System.out.println(celsius + " -> " + fahrenheit);
            } catch (InterruptedException e) {
                System.out.println("Error: el hilo fue interrumpido.");
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                System.out.println("Error al ejecutar la tarea: " + e.getMessage());
            }
        }

        ejecutor.shutdown();
    }
}
