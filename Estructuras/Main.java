public class Main {
    public static void main(String[] args) {
        // Pila
        Pila pila = new Pila();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.pintarPila();
        pila.pop();
        pila.pintarPila();

        System.out.println("----------------");

        // Cola
        Cola cola = new Cola();
        cola.encolar(1);
        cola.encolar(2);
        cola.encolar(3);
        cola.pintarCola();
        cola.desencolar();
        cola.pintarCola();
    }
}
