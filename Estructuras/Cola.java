import java.util.*;

public class Cola {
    private int[] elementos;
    private int frente;
    private int finalCola;
    private int tamaño;
    private int capacidad;

    
    public Cola() {
        capacidad = 5;
        elementos = new int[capacidad];
        frente = 0;
        finalCola = -1;
        tamaño = 0;
    }

    // Método encolar 
    public void encolar(int valor) {
        if (tamaño == capacidad) {
            System.out.println("⚠️ La cola está llena.");
            return;
        }
        finalCola = (finalCola + 1) % capacidad;
        elementos[finalCola] = valor;
        tamaño++;
    }

    
    public int desencolar() {
        if (tamaño == 0) {
            System.out.println("⚠️ La cola está vacía.");
            return -1;
        }
        int valor = elementos[frente];
        frente = (frente + 1) % capacidad;
        tamaño--;
        return valor;
    }

    
    public void pintarCola() {
        System.out.print("Cola: [ ");
        for (int i = 0; i < tamaño; i++) {
            System.out.print(elementos[(frente + i) % capacidad] + " ");
        }
        System.out.println("]");
    }
}
