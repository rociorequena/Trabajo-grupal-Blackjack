# Trabajo-grupal-Blackjack

ORGANZACION INICIAL:


1. CLASES QUE VAMOS A CREAR 

DECISIONES FINALES 4 ARCHIVOD:

CARTA(VALOR, PALO, BARAJA COMPLETA (IMPRIMIR BARAJA) Metodos( Imprimir, cambiar baraja , ))

JUGADOR(NOMBRE, SALDO, LLAMAMOS A CARTA, metodos( imprimir, crear crupier,  ) )

PARTIDA(PEDIR, REPARTIR Y PLANTARSE.) SUMA DE LAS CARTAS DE LOS VALORES, VISTORIA DERROTA,  
SI VICTORIA SALDO APUESTA SE LE DEVUELVE MAS LA MISMA CANTIDAD Y SI NO LA BANCA SE LLAVA LA APUESTA

BLACKJACK
   

----------------------------------------------------

2. DETALLES ABIERTOS DEL ENUNCIADO QUE HAY QUE CONCRETAR

   A) ¿CUÁNDO SE APUESTA?
      Antes de repartir las cartas (como en el BlackJack real, para no ver los puntos antes).


   B) ¿CÓMO SE PAGA la APUESTA?
     VALOR APOSTADO *2

   C) REGLA DE EMPATE 
       En empate no gana ni pierde nadie (se devuelve la apuesta).

   D) ¿QUÉ PASA SI EL JUGADOR SE PASA DE 21?
      Regla de casino: si el jugador se pasa de 21 pierde automáticamente y el crupier no juega.
  

   E) CARTAS INICIALES Y TOPE DEL CRUPIER
      -SE MUESTRAN LAS 2 CARTAS DEL JUGADOR Y EL CUPRIER REVELA SOLO 1 DE MANERA ALEATORIA, LA SEGUNDA CARTA DEL CUPRIER SE MANTIENE EN SECRETO HASTA QUE EL JUGADOR SE PASE DE 
       21 O SE PLANTE, A NO SER QUE LA SUMA DE LAS CARTAS DEL CUPRIER SEAN 21 A NO SER QUE EL CUPRIER Y EL JUGADOR INICIE LA PARTIDA AMBOS CON EL VALOR 21
      - Cartas al empezar la ronda:  2 cartas (clásico, actual)  
      - Cuándo se planta el crupier:  Al llegar a 17 

   F) VALOR DEL AS (1 u 11)
      Automático: vale 11 si no te pasas de 21 y si te pasas de 21 pasa a 1 el valor de la carta.
      
   G) BARAJA ENTRE RONDAS Y MEZCLA
      NO SE MEZCLAN NI BARAJAN SE REPITE LA MATRIZ SOLO CAMBIAN LOS NUMEROS DE LAS CARTAS Y UNA VEZ USADAS ESAS CARTAS LOS VALORES PASAN A PONERSE AL FINAL DE LA MISMA MATRIZ.
      

    

   12/12/2026 - Miguel  Cambio 1.0
      -Se ha creado la baraja en la clase Carta 
      -Se ha añadido el metodo (crearBaraja , imprimirBaraja)
      Con sus respectivos comentarios.
      
   12/12/2026 - Miguel Cambio 1.2
      -Se añadio el metodo revolver cartas 
      -se añadio Un metodo que devuelve el valor de cada carta( incompleto)

   14/12/2026 - Rocío 1er cambio (primeras horas)
      -Se ha creado la estructura inicial de la clase Jugador (nombre, saldo y vector mano)
      -Se han añadido constructores, get/set, crearCrupier, recibirCarta, limpiarMano e imprimir
      (pendiente integrar el calculo de puntos y carta oculta cuando se complete Carta)

   14/12/2026 - Miguel Cambio 1.3 (Clase Programación)
   -Clase Carta completa(el método  valorCarta completo)
   -El As vale por defecto 11, crear un método para cambiarlo según la suma.
   -Se ha eliminado la clase Partida
    

