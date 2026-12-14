package Black_Jack;

public class Jugador {
    // Nombre del jugador (o "Crupier" si es la maquina)
    private String nombre;
    // Dinero disponible del jugador para apostar
    private double saldo;
    // Vector con el texto de las cartas que tiene en la mano (ej. "A de Corazón")
    private String[] mano;
    // Vector paralelo del mismo tamaño con los puntos de cada carta de la mano
    // (el As entra valiendo 11 desde Carta y luego se ajusta a 1 en Black_Jack si pasa de 21)
    private int[] valoresMano;

    // Constructor por defecto: crea un jugador sin nombre, con 100 euros de saldo y la mano vacia
    public Jugador() {
        this.nombre = "";
        this.saldo = 100;
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Constructor por parametros: asigna nombre y saldo inicial con la mano vacia
    public Jugador(String nombre, double saldo) {
        this.nombre = nombre;
        // Usa setSaldo para asegurar que nunca se cree un jugador con saldo negativo
        this.setSaldo(saldo);
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Constructor por copia: duplica los datos de otro jugador creando vectores nuevos independientes
    public Jugador(Jugador copia) {
        this.nombre = copia.getNombre();
        this.saldo = copia.getSaldo();

        // Reserva espacio nuevo para los dos vectores y copia elemento a elemento
        // para que modificar la copia no afecte al jugador original
        this.mano = new String[copia.getMano().length];
        this.valoresMano = new int[copia.getValoresMano().length];

        for (int i = 0; i < copia.getMano().length; i++) {
            this.mano[i] = copia.getMano()[i];
        }
        for (int i = 0; i < copia.getValoresMano().length; i++) {
            this.valoresMano[i] = copia.getValoresMano()[i];
        }
    }

    // Devuelve el nombre del jugador
    public String getNombre() {
        return this.nombre;
    }

    // Modifica el nombre del jugador
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve el saldo actual del jugador
    public double getSaldo() {
        return this.saldo;
    }

    // Actualiza el saldo evitando que pueda quedar en numeros negativos
    public void setSaldo(double saldo) {
        if (saldo < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }

    // Devuelve el vector con los textos de las cartas de la mano
    public String[] getMano() {
        return this.mano;
    }

    // Sustituye el vector de cartas de la mano
    public void setMano(String[] mano) {
        this.mano = mano;
    }

    // Devuelve el vector con los valores numericos de las cartas de la mano
    // (Black_Jack lo usa para cambiar un 11 por un 1 cuando hay un As y se supera 21)
    public int[] getValoresMano() {
        return this.valoresMano;
    }

    // Sustituye el vector de valores de la mano
    public void setValoresMano(int[] valoresMano) {
        this.valoresMano = valoresMano;
    }

    // Metodo estatico que crea y devuelve un objeto Jugador configurado como Crupier (la maquina)
    // Se llama directamente con Jugador.crearCrupier() y lleva saldo 0 porque representa a la banca
    public static Jugador crearCrupier() {
        Jugador crupier = new Jugador("Crupier", 0);
        return crupier;
    }

    // Conecta Jugador con Carta: roba la primera carta de la baraja, la guarda en la mano y la manda al final
    public String robarCarta(Carta baraja) {
        // Obtiene el texto de la carta que esta en la posicion 0 de la baraja
        String nuevaCarta = baraja.getCarta(0);
        // Calcula su valor numerico usando el metodo valorCarta de la clase Carta
        int valor = baraja.valorCarta(0);
        // Guarda la carta y su valor en los dos vectores de la mano del jugador
        this.recibirCarta(nuevaCarta, valor);
        // Mueve la carta usada al final de la baraja para no repetirla en la misma ronda
        baraja.pasarAlFinal();
        // Devuelve el texto de la carta robada para poder mostrarlo por pantalla en Black_Jack
        return nuevaCarta;
    }

    // Añade una carta y su valor al final de la mano ampliando ambos vectores en una posicion
    public void recibirCarta(String nuevaCarta, int valor) {
        // Como los arrays tienen tamaño fijo, se crean dos vectores nuevos con un hueco mas
        String[] nuevaMano = new String[this.mano.length + 1];
        int[] nuevosValores = new int[this.valoresMano.length + 1];

        // Copia todas las cartas y valores que el jugador ya tenia
        for (int i = 0; i < this.mano.length; i++) {
            nuevaMano[i] = this.mano[i];
            nuevosValores[i] = this.valoresMano[i];
        }

        // Coloca la nueva carta y su valor en la ultima posicion
        nuevaMano[nuevaMano.length - 1] = nuevaCarta;
        nuevosValores[nuevosValores.length - 1] = valor;

        // Sustituye los vectores antiguos por los nuevos ya actualizados
        this.mano = nuevaMano;
        this.valoresMano = nuevosValores;
    }

    // Vacia la mano y sus valores dejandolos con tamaño 0 al comenzar una ronda nueva
    public void limpiarMano() {
        this.mano = new String[0];
        this.valoresMano = new int[0];
    }

    // Recorre el vector de valores de la mano y devuelve la suma total de puntos
    public int sumarPuntos() {
        int total = 0;
        for (int i = 0; i < this.valoresMano.length; i++) {
            total = total + this.valoresMano[i];
        }
        return total;
    }

    // Devuelve true si el jugador todavia tiene dinero para seguir jugando y false si llego a 0
    public boolean tieneSaldo() {
        return this.saldo > 0;
    }

    // Resta del saldo la apuesta realizada antes de repartir las cartas
    public void descontarApuesta(double cantidad) {
        // Solo descuenta si la cantidad es positiva y no supera el saldo disponible
        if (cantidad > 0 && cantidad <= this.saldo) {
            this.setSaldo(this.saldo - cantidad);
        }
    }

    // Añade dinero al saldo (el doble de la apuesta al ganar, o la apuesta devuelta en caso de empate)
    public void sumarPremio(double cantidad) {
        if (cantidad > 0) {
            this.setSaldo(this.saldo + cantidad);
        }
    }

    // Imprime por consola todas las cartas de la mano, el valor de cada una y la suma total
    public void imprimir() {
        // Si es el crupier no muestra saldo porque es la banca; si es el jugador si muestra su dinero
        if (this.getNombre().equals("Crupier")) {
            System.out.println("--- Cartas de " + this.getNombre() + " ---");
        } else {
            System.out.println("--- Cartas de " + this.getNombre() + " (Saldo: " + this.getSaldo() + " euros) ---");
        }

        // Comprueba si todavia no tiene cartas repartidas
        if (this.mano.length == 0) {
            System.out.println("  (Sin cartas en la mano)");
        } else {
            // Recorre la mano mostrando cada carta numerada con sus puntos actuales
            for (int i = 0; i < this.mano.length; i++) {
                System.out.println("  " + (i + 1) + ". " + this.mano[i] + " (" + this.valoresMano[i] + " puntos)");
            }
            // Muestra la suma total al final
            System.out.println("  >> Total actual: " + this.sumarPuntos() + " puntos");
        }
    }

    // Imprime la mano del crupier al inicio de la ronda revelando solo una carta elegida al azar
    // El parametro indiceVisible (0 o 1) indica que posicion se muestra y cual queda oculta
    public void imprimirConCartaOculta(int indiceVisible) {
        System.out.println("--- Cartas de " + this.getNombre() + " ---");
        for (int i = 0; i < this.mano.length; i++) {
            if (i == indiceVisible) {
                // Muestra la carta que coincide con la posicion elegida al azar
                System.out.println("  " + (i + 1) + ". " + this.mano[i] + " (" + this.valoresMano[i] + " puntos)");
            } else {
                // Oculta la otra carta hasta que el jugador se plante o se pase de 21
                System.out.println("  " + (i + 1) + ". [Carta oculta]");
            }
        }
    }
}