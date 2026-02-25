package Cartas;

public class Carta {
    // Definimos los palos como constantes para evitar errores de escritura
    private static final String[] PALOS = {"Oros", "Copas", "Espadas", "Bastos"};
    
    private String palo;
    private int numero;

    public Carta(int numero, String palo) {
        this.numero = numero;
        this.palo = palo;
    }

    // Método para mostrar la carta como texto
    @Override
    public String toString() {
        return numero + " de " + palo;
    }

    // Sobrescribimos equals para que ArrayList.contains() funcione correctamente
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Carta otra = (Carta) obj;
        return numero == otra.numero && palo.equals(otra.palo);
    }
}