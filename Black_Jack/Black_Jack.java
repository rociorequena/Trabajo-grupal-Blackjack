package Black_Jack;

import java.util.Scanner;

public class Black_Jack {
    // Atributos privados: baraja, jugador humano, crupier y apuesta de la ronda actual
    private Carta baraja;
    private Jugador jugador;
    private Jugador crupier;
    private double apuestaActual;

    // Constructor por defecto que genera la baraja, la baraja al azar y crea jugador y crupier
    public Black_Jack() {
        this.baraja = new Carta();
        this.baraja.crearBaraja();
        this.baraja.revolverBaraja(50);
        this.jugador = new Jugador();
        this.crupier = Jugador.crearCrupier();
        this.apuestaActual = 0;
    }

    // Metodos get y set para consultar y modificar los atributos
    public Carta getBaraja() {
        return this.baraja;
    }

    public void setBaraja(Carta baraja) {
        this.baraja = baraja;
    }

    public Jugador getJugador() {
        return this.jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Jugador getCrupier() {
        return this.crupier;
    }

    public void setCrupier(Jugador crupier) {
        this.crupier = crupier;
    }

    public double getApuestaActual() {
        return this.apuestaActual;
    }

    public void setApuestaActual(double apuestaActual) {
        this.apuestaActual = apuestaActual;
    }

    // Cambia automaticamente el valor de los Ases de 11 a 1 si la suma de la mano supera 21
    public void ajustarAs(Jugador destino) {
        // Obtiene el vector con los valores actuales de las cartas del jugador o crupier
        int[] valores = destino.getValoresMano();

        // Recorre los valores y, mientras el total supere 21, convierte cada 11 (As) en 1
        for (int i = 0; i < valores.length; i++) {
            if (destino.sumarPuntos() > 21 && valores[i] == 11) {
                valores[i] = 1;
            }
        }

        // Guarda el vector actualizado con los Ases ya ajustados
        destino.setValoresMano(valores);
    }

    // Calcula y devuelve la suma total de puntos de la mano tras comprobar los Ases
    public int sumaCartas(Jugador destino) {
        this.ajustarAs(destino);
        return destino.sumarPuntos();
    }

    // Reparte una carta de la baraja al jugador indicado y ajusta el valor del As si hace falta
    public String pedir(Jugador destino) {
        // Roba la primera carta de la baraja, la añade a la mano y la manda al final de la baraja
        String cartaRobada = destino.robarCarta(this.baraja);
        // Comprueba si al añadir esa carta conviene cambiar algun As de 11 a 1
        this.ajustarAs(destino);
        return cartaRobada;
    }

    // Prepara el inicio de una ronda: vacia ambas manos y reparte 2 cartas al jugador y 2 al crupier
    public void repartir() {
        this.jugador.limpiarMano();
        this.crupier.limpiarMano();

        // Dos cartas iniciales para el jugador
        this.pedir(this.jugador);
        this.pedir(this.jugador);

        // Dos cartas iniciales para el crupier
        this.pedir(this.crupier);
        this.pedir(this.crupier);
    }

    // Pide al jugador cuanto quiere apostar antes de repartir y descuenta la apuesta de su saldo
    public void pedirApuesta(Scanner sc) {
        double cantidad;
        System.out.println("-------------------------------------------------");
        System.out.println("Saldo disponible: " + this.jugador.getSaldo() + " euros");

        // Repite la peticion hasta que introduzca una apuesta valida (mayor que 0 y dentro de su saldo)
        do {
            System.out.print("Cantidad de la apuesta: ");
            cantidad = sc.nextDouble();
            sc.nextLine();

            if (cantidad <= 0) {
                System.out.println("Error: la apuesta debe ser mayor que 0.");
            } else if (cantidad > this.jugador.getSaldo()) {
                System.out.println("Error: no tienes suficiente saldo (" + this.jugador.getSaldo() + " euros).");
            }
        } while (cantidad <= 0 || cantidad > this.jugador.getSaldo());

        // Guarda la apuesta actual y la resta del saldo disponible
        this.apuestaActual = cantidad;
        this.jugador.descontarApuesta(cantidad);
        System.out.println("Apuesta aceptada: " + this.apuestaActual + " euros. Saldo restante: "
                + this.jugador.getSaldo() + " euros.");
        System.out.println("-------------------------------------------------");
    }
}