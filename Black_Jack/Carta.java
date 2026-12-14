package Black_Jack;

public class Carta {
    //Se crean los atributos 
    private final String [] carta; //en este vector se almacenaran el tipo de carta (A,1,2...Q,K.)
    private final String[] palo;    //En este vector se  guardaran los palos(Corazón...)
    private final String[] baraja;  //Aquie se uniran las variables anteriores creando la baraja(A de Corazon...)

    //Constructor por defecto
    public Carta(){
        this.carta=new String []{"A","2","3","4","5","6","7","8","9","10","J","Q","K"};
        this.palo=new String[]{"Brillo","Trébol","Corazón","Corazón Negro"};
        this.baraja=new String[52];//Tamaño de la baraja

    }



    public void crearBaraja(){//Metodo para uinir las cartas con sus palos
        int cont_posicion=0; //Contador que sirve para saber el indice actual

        for(int i=0;i<palo.length;i++){ //recorremos los palos

            for(int j=0;j<carta.length;j++){// por cada palo pasan las diferentes cartas
                //Se guarda las combinaciones en el vector baraja
                baraja[cont_posicion]=carta[j]+" de "+palo[i]; //se utiliza el contador pra poder elegir el indice donde guardamos la combinación
                cont_posicion++; //se aumenta el contador después de cada carta
            }
        }

    }

    public void revolverBaraja(int veces){//se pide el numero de vueltas
        int cont =0;

        //El bucle while repite la cantida de veces que el bucle for baraja todas las cartas
        while(cont<veces){ //Baraja las cartas la cantidad de veces introducidas
            //// System.out.println("vuelta "+cont); 
            String almacenCarta=null; //variable almacen
            
            for(int i=0; i<baraja.length;i++){ //recorre la baraja 52 veces cambiando el contenido de forma más pareja
                int indice_azar = (int)(Math.random() * (51 - 0 + 1)) + 0; //variable aleatoria que se usara como indice
                almacenCarta=baraja[i]; //se almacena la inf de la pocicion actual de i.
                baraja[i]=baraja[indice_azar]; //Cambia e contenido del indice i por el aleatorio
                baraja[indice_azar]=almacenCarta; //el indice aleatorio cambia por el almacenado
                
            }
            cont++;
            
        }
       
    }

    //Funcion que devuelve el valor de la carta
    //se introduce el indice de la carta que queremos conocer su valor (puede cambiar el contenido)
    public int valorCarta(int cartaIndice) { 

        // split  corta por los espacios y se toma el primer trozo: si la carta es "A de trébol" el trozo es "A"
        String valor = baraja[cartaIndice].split(" ")[0]; // variable que almacena el el trozo de la posicion


        if (valor.equals("A")) { //comparador de String
            return 11;
        }
        else if (valor.equals("J") || valor.equals("Q") || valor.equals("K")) {//Las cartas que tengan una de estas letras valen 10
            return 10;
        }
        return Integer.parseInt(valor);   // convierte un string en un  numero entero  y regresa los numeros del "2" al "10"
    }

    // Añadido por Rocio para poder conectar Carta con Jugador y Black_Jack:
    // Devuelve el texto de la carta que esta en la posicion indicada (ej. "A de Trébol")
    // Hace falta porque el vector baraja es private y desde Jugador no se puede leer directamente
    public String getCarta(int cartaIndice) {
        return this.baraja[cartaIndice];
    }

    // Añadido por Rocio para cumplir el punto G del README (las cartas usadas pasan al final de la baraja):
    // Saca la carta de la posicion 0, desplaza el resto un sitio hacia delante y la coloca en la ultima posicion
    public void pasarAlFinal() {
        // Guarda temporalmente la carta que se acaba de repartir (la primera del vector)
        String cartaUsada = this.baraja[0];

        // Desplaza todas las cartas una posicion a la izquierda (la 1 pasa a la 0, la 2 a la 1, etc.)
        for (int i = 0; i < this.baraja.length - 1; i++) {
            this.baraja[i] = this.baraja[i + 1];
        }

        // Coloca la carta usada al final del vector (posicion 51)
        this.baraja[this.baraja.length - 1] = cartaUsada;
    }

    public void imprimirBaraja(){
        System.out.println("La baraja esta compuesta por: ");
        for(int i=0; i<baraja.length;i++){//Recorre la baraja
            System.out.println( baraja[i]);//Imprime el valor de los indices
        }

    }




    public static void main(String[] args) {

        Carta baraja1=new Carta();
        baraja1.crearBaraja();
        System.out.println("===========Baraja Ordenada============<");
        baraja1.imprimirBaraja();
        System.out.println("===========Baraja Revuelta============<");
        baraja1.revolverBaraja(50);
        baraja1.imprimirBaraja();
        
        
    }
}