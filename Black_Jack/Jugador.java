package Black_Jack;

public class Jugador {
    // Atributos privados: nombre, saldo disponible, vector con las cartas de la mano y vector con sus valores
    private String nombre;
    private double saldo;
    private String[] mano;
    private int[] valoresMano;

    // Constructor por defecto que inicializa un jugador con 100 euros y la mano vacia
    public Jugador() {
        this.nombre = "";
        this.saldo = 100;
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Constructor por parametros con nombre y saldo inicial
    public Jugador(String nombre, double saldo) {
        this.nombre = nombre;
        this.setSaldo(saldo);
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Constructor por copia que duplica el jugador y sus vectores sin compartir referencias
    public Jugador(Jugador copia) {
        this.nombre = copia.getNombre();
        this.saldo = copia.getSaldo();
        this.mano = new String[copia.getMano().length];
        this.valoresMano = new int[copia.getValoresMano().length];

        for (int i = 0; i < copia.getMano().length; i++) {
            this.mano[i] = copia.getMano()[i];
        }
        for (int i = 0; i < copia.getValoresMano().length; i++) {
            this.valoresMano[i] = copia.getValoresMano()[i];
        }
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

    public int[] getValoresMano() {
        return this.valoresMano;
    }

    public void setValoresMano(int[] valoresMano) {
        this.valoresMano = valoresMano;
    }

    // Crea y devuelve un objeto Jugador configurado como Crupier
    public static Jugador crearCrupier() {
        Jugador crupier = new Jugador("Crupier", 0);
        return crupier;
    }

    // Añade una carta y su valor a la mano redimensionando ambos vectores con una posicion mas
    public void recibirCarta(String nuevaCarta, int valor) {
        String[] nuevaMano = new String[this.mano.length + 1];
        int[] nuevosValores = new int[this.valoresMano.length + 1];

        for (int i = 0; i < this.mano.length; i++) {
            nuevaMano[i] = this.mano[i];
            nuevosValores[i] = this.valoresMano[i];
        }

        nuevaMano[nuevaMano.length - 1] = nuevaCarta;
        nuevosValores[nuevosValores.length - 1] = valor;

        this.mano = nuevaMano;
        this.valoresMano = nuevosValores;
    }

    // Vacia los vectores de la mano al empezar una nueva ronda
    public void limpiarMano() {
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Suma los valores actuales de las cartas de la mano
    public int sumarPuntos() {
        int total = 0;
        for (int i = 0; i < this.valoresMano.length; i++) {
            total = total + this.valoresMano[i];
        }
        return total;
    }

    // Comprueba si el jugador todavia tiene saldo disponible para seguir jugando
    public boolean tieneSaldo() {
        return this.saldo > 0;
    }

    // Descuenta del saldo la cantidad apostada al inicio de la ronda
    public void descontarApuesta(double cantidad) {
        if (cantidad > 0 && cantidad <= this.saldo) {
            this.setSaldo(this.saldo - cantidad);
        }
    }

    // Suma al saldo el premio ganado o la apuesta devuelta en caso de empate
    public void sumarPremio(double cantidad) {
        if (cantidad > 0) {
            this.setSaldo(this.saldo + cantidad);
        }
    }

    // Muestra por consola la mano completa del jugador y su puntuacion actual
    public void imprimir() {
        if (this.getNombre().equals("Crupier")) {
            System.out.println("--- Mano de " + this.getNombre() + " ---");
        } else {
            System.out.println("--- Mano de " + this.getNombre() + " (Saldo: " + this.getSaldo() + " euros) ---");
        }

        if (this.mano.length == 0) {
            System.out.println("  (Sin cartas en la mano)");
        } else {
            for (int i = 0; i < this.mano.length; i++) {
                System.out.println("  " + (i + 1) + ". " + this.mano[i] + " (" + this.valoresMano[i] + " puntos)");
            }
            System.out.println("  >> Total actual: " + this.sumarPuntos() + " puntos");
        }
    }

    // Muestra la mano del crupier revelando solo la carta de indiceVisible y ocultando el resto
    public void imprimirConCartaOculta(int indiceVisible) {
        System.out.println("--- Mano de " + this.getNombre() + " ---");
        for (int i = 0; i < this.mano.length; i++) {
            if (i == indiceVisible) {
                System.out.println("  " + (i + 1) + ". " + this.mano[i] + " (" + this.valoresMano[i] + " puntos)");
            } else {
                System.out.println("  " + (i + 1) + ". [Carta oculta]");
            }
        }
    }
}