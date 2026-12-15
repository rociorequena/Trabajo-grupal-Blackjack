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

    // Turno del crupier cuando el jugador se planta: destapa sus cartas y pide hasta llegar a 17 o mas
    public void plantarse() {
        System.out.println();
        System.out.println("------------- TURNO DEL CRUPIER -------------");
        System.out.println("El crupier muestra sus cartas:");
        this.crupier.imprimir();

        // El crupier roba cartas automaticamente mientras tenga menos de 17 puntos
        while (this.sumaCartas(this.crupier) < 17) {
            String robada = this.pedir(this.crupier);
            System.out.println("El crupier pide carta y saca: " + robada);
            System.out.println("  >> Puntuacion actual del crupier: " + this.sumaCartas(this.crupier));
        }

        // Indica si el crupier se ha pasado de 21 o con cuantos puntos se planta
        if (this.sumaCartas(this.crupier) > 21) {
            System.out.println("El crupier se ha pasado de 21.");
        } else {
            System.out.println("El crupier se planta con " + this.sumaCartas(this.crupier) + " puntos.");
        }
    }

    // Compara las puntuaciones finales, muestra el ganador y actualiza el saldo segun el resultado
    public void ganaOPierde() {
        int puntosJugador = this.sumaCartas(this.jugador);
        int puntosCrupier = this.sumaCartas(this.crupier);

        System.out.println();
        System.out.println("-------------------------------------------------");
        System.out.println(this.jugador.getNombre() + ": " + puntosJugador + " puntos");
        System.out.println("Crupier: " + puntosCrupier + " puntos");

        if (puntosJugador > 21) {
            // Regla de casino: si el jugador se pasa de 21 pierde automaticamente (la apuesta ya fue descontada)
            System.out.println("El ganador es: Crupier (te has pasado de 21).");
        } else if (puntosCrupier > 21 || puntosJugador > puntosCrupier) {
            // Victoria del jugador: recibe el doble de lo apostado (recupera su apuesta mas la misma cantidad)
            double premio = this.apuestaActual * 2;
            this.jugador.sumarPremio(premio);
            System.out.println("El ganador es: " + this.jugador.getNombre()
                    + ". Ganas " + premio + " euros.");
        } else if (puntosJugador < puntosCrupier) {
            // Derrota: el crupier se acerca mas a 21 y la banca se queda con la apuesta
            System.out.println("El ganador es: Crupier.");
        } else {
            // Empate: no gana ni pierde nadie y se devuelve la cantidad apostada al saldo del jugador
            this.jugador.sumarPremio(this.apuestaActual);
            System.out.println("Ha sido un Empate. Se te devuelve tu apuesta de "
                    + this.apuestaActual + " euros.");
        }

        System.out.println("Saldo actual: " + this.jugador.getSaldo() + " euros");
        System.out.println("-------------------------------------------------");
    }

    // Ejecuta una ronda completa de BlackJack (apuesta, reparto, turno del jugador, turno del crupier y resultado)
    public void jugarRonda(Scanner sc) {
        // 1. Pide la apuesta antes de repartir las cartas
        this.pedirApuesta(sc);

        // 2. Reparte 2 cartas al jugador y 2 al crupier
        System.out.println();
        System.out.println("- Empieza Partida -");
        System.out.println("El crupier reparte las cartas...");
        this.repartir();

        int puntosCrupier = this.sumaCartas(this.crupier);

        // Muestra las 2 cartas del jugador
        System.out.println();
        this.jugador.imprimir();

        // Si el crupier sale con 21 de inicio enseña sus 2 cartas directamente (tanto si el jugador tiene 21 como si no)
        if (puntosCrupier == 21) {
            System.out.println();
            System.out.println("El crupier ha sacado 21 de inicio y muestra sus dos cartas:");
            this.crupier.imprimir();
            this.ganaOPierde();
        } else {
            // El crupier enseña solo 1 de sus dos cartas al azar (indice 0 o 1) y oculta la otra
            int cartaVisible = (int) (Math.random() * 2);
            System.out.println();
            this.crupier.imprimirConCartaOculta(cartaVisible);

            // 3. Turno del jugador: puede pedir cartas o plantarse mientras no se plante ni llegue a 21
            boolean plantado = false;
            while (!plantado && this.sumaCartas(this.jugador) < 21) {
                System.out.println();
                System.out.println("------------");
                System.out.println("1. Pedir");
                System.out.println("2. Plantarse");
                System.out.println("------------");
                System.out.print("Elige una opcion: ");
                int opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        // Roba una carta mas y muestra la mano actualizada
                        String cartaRobada = this.pedir(this.jugador);
                        System.out.println("Has pedido carta y te ha salido: " + cartaRobada);
                        this.jugador.imprimir();
                        break;
                    case 2:
                        // Termina el turno del jugador para dar paso al crupier
                        plantado = true;
                        System.out.println(this.jugador.getNombre() + " se planta con "
                                + this.sumaCartas(this.jugador) + " puntos.");
                        break;
                    default:
                        System.out.println("Opcion no valida, elige 1 (Pedir) o 2 (Plantarse).");
                        break;
                }
            }

            // 4. Si el jugador se paso de 21 pierde sin que el crupier pida cartas; si no, juega el crupier
            if (this.sumaCartas(this.jugador) > 21) {
                System.out.println();
                System.out.println("Te has pasado de 21. El crupier muestra su mano pero no necesita jugar:");
                this.crupier.imprimir();
            } else {
                this.plantarse();
            }

            // 5. Resuelve quien gana y actualiza el saldo
            this.ganaOPierde();
        }
    }

    // Muestra el menu principal del juego hasta que el jugador elija salir o se quede sin dinero
    public void iniciarMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("-------------------------------------------------");
        System.out.println("                    BLACKJACK                    ");
        System.out.println("-------------------------------------------------");
        System.out.print("Introduce tu nombre de jugador: ");
        String nombre = sc.nextLine();
        this.jugador.setNombre(nombre);

        System.out.println("Bienvenido/a " + this.jugador.getNombre()
                + ", empiezas con " + this.jugador.getSaldo() + " euros.");

        int opcion = 0;
        // Mantiene el menu activo mientras no elija Salir (2) y todavia le quede saldo
        while (opcion != 2 && this.jugador.tieneSaldo()) {
            System.out.println();
            System.out.println("-------------------- MENU --------------------");
            System.out.println("1. Iniciar Partida");
            System.out.println("2. Salir");
            System.out.println("----------------------------------------------");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    this.jugarRonda(sc);
                    // Si tras la ronda se quedo a 0 euros, avisa del fin del juego
                    if (!this.jugador.tieneSaldo()) {
                        System.out.println();
                        System.out.println("Te has quedado sin dinero. Fin del juego.");
                    }
                    break;
                case 2:
                    System.out.println("Has decidido salir de la partida.");
                    break;
                default:
                    System.out.println("Opcion incorrecta, elige 1 o 2.");
                    break;
            }
        }

        System.out.println();
        System.out.println("Gracias por jugar, " + this.jugador.getNombre()
                + ". Saldo final: " + this.jugador.getSaldo() + " euros.");
        sc.close();
    }

    public static void main(String[] args) {
        // Crea el objeto Black_Jack (con baraja creada y revuelta) y arranca el menu
        Black_Jack partida = new Black_Jack();
        partida.iniciarMenu();
    }
}