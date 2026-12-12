package Black_Jack;

public class Carta {
    //Se crean los atributos 
    private final String [] carta; //en este vector se almacenaran el tipo de carta (A,1,2...Q,K.)
    private final String[] palo;    //En este vector se  guardaran los palos(Corazón...)
    private final String[] baraja;  //Aquie se uniran las variables anteriores creando la baraja(A de Corazon...)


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

    public void imprimirBaraja(){
        System.out.println("La baraja esta compuesta por: ");
        for(int i=0; i<baraja.length;i++){//Recorre la baraja
            System.out.println( baraja[i]);//Imprime el valor de los indices
        }

    }




    public static void main(String[] args) {

        Carta baraja1=new Carta();
        baraja1.crearBaraja();
        
        baraja1.imprimirBaraja();
        
    }
}
