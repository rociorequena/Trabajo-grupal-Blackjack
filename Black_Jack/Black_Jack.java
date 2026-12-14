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

}