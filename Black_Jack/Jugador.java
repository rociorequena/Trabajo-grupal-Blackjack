package Black_Jack;

public class Jugador {
    // Atributos privados: nombre, saldo disponible y vector con las cartas de la mano
    private String nombre;
    private double saldo;
    private String[] mano;

    // Constructor por defecto que inicializa un jugador con 100 euros y la mano vacia
    public Jugador() {
        this.nombre = "";
        this.saldo = 100;
        this.mano = new String[0];
    }

    // Constructor por parametros con nombre y saldo inicial
    public Jugador(String nombre, double saldo) {
        this.nombre = nombre;
        this.setSaldo(saldo);
        this.mano = new String[0];
    }

    // Metodos get y set para consultar y modificar los atributos
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        // Evita que el saldo quede por debajo de cero
        if (saldo < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }

    public String[] getMano() {
        return this.mano;
    }

    public void setMano(String[] mano) {
        this.mano = mano;
    }

    // Crea y devuelve un objeto Jugador configurado como Crupier
    public static Jugador crearCrupier() {
        Jugador crupier = new Jugador("Crupier", 0);
        return crupier;
    }

    // Añade una carta nueva a la mano creando un vector con una posicion mas
    public void recibirCarta(String nuevaCarta) {
        String[] nuevaMano = new String[this.mano.length + 1];

        for (int i = 0; i < this.mano.length; i++) {
            nuevaMano[i] = this.mano[i];
        }

        nuevaMano[nuevaMano.length - 1] = nuevaCarta;
        this.mano = nuevaMano;
    }

    // Vacia el vector de la mano para empezar una ronda nueva
    public void limpiarMano() {
        this.mano = new String[0];
    }

    // Muestra el nombre, el saldo y las cartas actuales de la mano (pendiente sumar puntos al completar Carta)
    public void imprimir() {
        System.out.println("--- Jugador: " + this.getNombre() + " | Saldo: " + this.getSaldo() + " euros ---");
        if (this.mano.length == 0) {
            System.out.println("  (Sin cartas en la mano)");
        } else {
            for (int i = 0; i < this.mano.length; i++) {
                System.out.println("  " + (i + 1) + ". " + this.mano[i]);
            }
        }
    }
}