package TresRatlla;

import java.util.Random;
import java.util.Scanner;
//Millores;M3,M6,M7
public class Modificacions {
        public enum VALOR {BUIDA, CERCLE, CREU};
        public static VALOR[][] tauler;
        public enum RESULTAT {EN_JOC, GUANYADOR_A, GUANYADOR_B, EMPAT};
        public static RESULTAT resultat;
        public enum TORN {JUGADOR_A, JUGADOR_B};
        public static TORN torn;
        public static int numTirades;
        //array amb els noms dels dos jugadors.
        public static String[] nomsJugadors = new String[2];

        //  array per guardar les victòries de cada jugador.
        public static int[] victories = new int[2];

        // array per guardar els resultats de les partides.
        public static RESULTAT[] historialResultats = new RESULTAT[100];
        public static int numPartides = 0;

        static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Nom del jugador A (X): ");
            nomsJugadors[0] = input.nextLine();

            System.out.print("Nom del jugador B (O): ");
            nomsJugadors[1] = input.nextLine();

            inicialitzaPartida();
            mostrarTauler(tauler);

            while (!partidaAcabada()) {
                // mostram el nom del jugador que té el torn.
                System.out.println("És el torn de " + nomDelTorn(torn) + ".");
                ferTrirada(input, torn, tauler);
                mostrarTauler(tauler);
                resultat = comprovaResultat(tauler);

                if (!partidaAcabada()) {
                    torn = canviarTorn(torn);
                }
            }

            //  guarda  resultats de la partida dins un array.
            if (numPartides < historialResultats.length) {
                historialResultats[numPartides] = resultat;
                numPartides++;
            }

            if (resultat == RESULTAT.GUANYADOR_A) {
                victories[0]++;
                System.out.println("Ha guanyat " + nomsJugadors[0] + "!");
            } else if (resultat == RESULTAT.GUANYADOR_B) {
                victories[1]++;
                System.out.println("Ha guanyat " + nomsJugadors[1] + "!");
            } else {
                System.out.println("La partida ha acabat en empat.");
            }

            System.out.println("Victòries de " + nomsJugadors[0] + ": " + victories[0]);
            System.out.println("Victòries de " + nomsJugadors[1] + ": " + victories[1]);
        }

        public static void inicialitzaPartida() {
            tauler = new VALOR[3][3];
            for (int i = 0; i < tauler.length; i++) {
                for (int j = 0; j < tauler.length; j++) {
                    tauler[i][j] = VALOR.BUIDA;}
            }

            resultat = RESULTAT.EN_JOC;

            //  Qui comença?
            Random aleatori = new Random();
            int jugadorInicial = aleatori.nextInt(2);
            torn = (jugadorInicial == 0) ? TORN.JUGADOR_A : TORN.JUGADOR_B;

            numTirades = 0;
        }

        public static void mostrarTauler(VALOR[][] t) {
            for (int i = 0; i < t.length; i++) {
                for (int j = 0; j < t.length; j++) {
                    System.out.print("|");
                    switch (t[i][j]) {
                        case BUIDA: System.out.print(" "); break;
                        case CERCLE: System.out.print("O"); break;
                        case CREU: System.out.print("X"); break;
                    }
                    if (j == t[i].length - 1) {System.out.print("|");}
                }
                System.out.println();}
        }

        public static boolean partidaAcabada() {return resultat != RESULTAT.EN_JOC;}
        public static String nomDelTorn(TORN torn) {return (torn == TORN.JUGADOR_A) ? nomsJugadors[0] : nomsJugadors[1];}
        public static void ferTrirada(Scanner input, TORN torn, VALOR[][] t) {
            int f, c;
            do {
                System.out.print("Indica la fila (1-3): ");
                f = input.nextInt() - 1;
                System.out.print("Indica la columna (1-3): ");
                c = input.nextInt() - 1;

                if (!tiradaValida(f, c, t)) {
                    System.out.println("Tirada no vàlida. Torna-ho a provar.");
                }
            } while (!tiradaValida(f, c, t));

            t[f][c] = (torn == TORN.JUGADOR_A) ? VALOR.CREU : VALOR.CERCLE;
            numTirades++;
        }
        public static boolean tiradaValida(int f, int c, VALOR[][] t) {return (f >= 0 && f < 3 && c >= 0 && c < 3 && t[f][c] == VALOR.BUIDA);}
        public static RESULTAT comprovaResultat(VALOR[][] t) {
            for (int i = 0; i < 3; i++) {
                if (t[i][0] != VALOR.BUIDA && t[i][0] == t[i][1] && t[i][1] == t[i][2]) {return (t[i][0] == VALOR.CREU) ? RESULTAT.GUANYADOR_A : RESULTAT.GUANYADOR_B;}
                if (t[0][i] != VALOR.BUIDA && t[0][i] == t[1][i] && t[1][i] == t[2][i]) {return (t[0][i] == VALOR.CREU) ? RESULTAT.GUANYADOR_A : RESULTAT.GUANYADOR_B;}}
            if (t[0][0] != VALOR.BUIDA && t[0][0] == t[1][1] && t[1][1] == t[2][2]) {return (t[0][0] == VALOR.CREU) ? RESULTAT.GUANYADOR_A : RESULTAT.GUANYADOR_B;}
            if (t[0][2] != VALOR.BUIDA && t[0][2] == t[1][1] && t[1][1] == t[2][0]) {return (t[0][2] == VALOR.CREU) ? RESULTAT.GUANYADOR_A : RESULTAT.GUANYADOR_B;}
            if (numTirades == 9) {return RESULTAT.EMPAT;}

            return RESULTAT.EN_JOC;}
        public static TORN canviarTorn(TORN torn) {
            if (torn == TORN.JUGADOR_A) {return TORN.JUGADOR_B;}
            else {return TORN.JUGADOR_A;}
        }
}

