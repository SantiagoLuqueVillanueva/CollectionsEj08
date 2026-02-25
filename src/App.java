import java.util.ArrayList;
import java.util.Random;
import Cartas.Carta;

public class App {
    public static void main(String[] args) {
        ArrayList<Carta> barajaDada = new ArrayList<>();
        String[] palos = {"Oros", "Copas", "Espadas", "Bastos"};
        Random gen = new Random();

        // El bucle continúa hasta que tengamos exactamente 10 cartas distintas
        while (barajaDada.size() < 10) {
            // Generamos número (1 al 7 o 10 al 12 para baraja de 40)
            int num = gen.nextInt(12) + 1;
            // Opcional: saltar el 8 y 9 si es baraja de 40 cartas
            if (num == 8 || num == 9) continue; 

            String palo = palos[gen.nextInt(4)];
            Carta nuevaCarta = new Carta(num, palo);

            // Verificamos si la carta ya existe en nuestra colección
            if (!barajaDada.contains(nuevaCarta)) {
                barajaDada.add(nuevaCarta);
            }
        }

        // Imprimimos el resultado
        System.out.println("Tus 10 cartas al azar son:");
        for (Carta c : barajaDada) {
            System.out.println(c);
        }
    }
}
