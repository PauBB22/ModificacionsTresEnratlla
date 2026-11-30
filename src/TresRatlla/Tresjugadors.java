package TresRatlla;

import java.util.Scanner;

public class Tresjugadors {

        public enum VALOR {BUIDA,CERCLE,CREU,ZETA};
        public static VALOR[][] tauler;

        public enum RESULTAT {EN_JOC, GUANYADOR_A,GUANYADOR_B,GUANYADOR_CEMPAT};
        public static RESULTAT resultat;

        public enum TORN {JUGADOR_A,JUGADOR_B,Jugador_C};
        public static TORN torn;
        public static int numTirades;

        static void main(String[] args) {
            Scanner input =new Scanner(System.in);

            inicialitzaPartida();
            mostrarTauler(tauler);
            while(!partidaAcabada()){
                ferTrirada(input,torn,tauler);
                mostrarTauler(tauler);
                resultat = comprovaResultat(tauler);
                torn = canviarTorn(torn);
            }
        }
        public static void inicialitzaPartida(){
            tauler = new VALOR[3][3];
            for(int i=0; i<tauler.length;i++){
                for(int j=0; j<tauler.length;j++){
                    tauler[i][j]= VALOR.BUIDA;
                }
            }
            resultat = RESULTAT.EN_JOC;
            torn = TORN.JUGADOR_A;
            numTirades = 0;

        }
        public static void mostrarTauler(VALOR[][] t){
            for(int i=0; i<t.length; i++){
                for(int j=0; j<t.length;j++){
                    System.out.print("|");
                    switch (t[i][j]){
                        case BUIDA :System.out.print(" ");break;
                        case CERCLE:System.out.print("O"); break;
                        case CREU:System.out.print("X"); break;
                        case ZETA:System.out.print("Z"); break;
                    }
                    if(j==t[i].length-1){
                        System.out.print("|");
                    }
                }
                System.out.println();

            }
        }
        public static boolean partidaAcabada(){return false;}
        public static void ferTrirada(Scanner input,TORN torn, VALOR[][] t){
            int f,c;
            do {
                System.out.print("Indica la fila; ");
                f = input.nextInt();
                System.out.print("Indica la columna; ");
                c = input.nextInt();
            }while (!tiradaValida(f,c,tauler));

            VALOR zeta = VALOR.ZETA;
            tauler[f][c] = (torn== TORN.JUGADOR_A)? VALOR.CREU: VALOR.CERCLE;
            numTirades++;
        }
        public static boolean tiradaValida(int f,int c, VALOR[][] t){
            return (f>=0 && f<3 && c>=0 && c<3 && t[f][c]== VALOR.BUIDA);

        }
        public static RESULTAT comprovaResultat(VALOR[][] t){return RESULTAT.EN_JOC;}
        public static TORN canviarTorn(TORN torn) {
            if (torn == TORN.JUGADOR_A) {
                return TORN.JUGADOR_B;}
            else if (torn==TORN.JUGADOR_B){return TORN.JUGADOR_A;}
            else{return TORN.Jugador_C;}
        }

}

