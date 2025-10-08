import java.util.*;

public class Pila {
    private int[] elementos;
    private int tope;
    private int capacidad;

    
    public Pila() {
        capacidad = 5;
        elementos = new int[capacidad];
        tope = -1; // pila vacía
    }

    // Método push
    public void push(int valor) {
        if (tope == capacidad - 1) {
            System.out.println("La pila está llena.");
            return;
        }
        elementos[++tope] = valor;
    }

    // Método pop
    public int pop() {
        if (tope == -1) {
            System.out.println("La pila está vacía.");
            return -1;
        }
        return elementos[tope--];
    }

    
    public void pintarPila() {
        System.out.println("Contenido de la pila:");
        for (int i = tope; i >= 0; i--) {
            System.out.println("| " + elementos[i] + " |");
        }
        System.out.println("-----");
    }
}
