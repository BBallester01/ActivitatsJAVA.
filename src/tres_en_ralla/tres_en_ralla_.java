package tres_en_ralla;

import java.util.Scanner;

public class tres_en_ralla_ {

    public enum VALOR {BUIDA, CERCLE, CREU}

    public static VALOR[][] tauler;

    public enum RESULTAT {EN_JOC, GUANYADOR_A, GUANYADOR_B, EMPAT}

    public static RESULTAT resultat;

    public enum TORN {JUGADOR_A, JUGADOR_B}

    public static TORN torn;
    public static int numTirades;

    static void main() {

        Scanner imput = new Scanner(System.in);

        inicialitzarPartida();
        mostrarTauler(tauler);
        while (!partidaAcabada()) {
            ferTirada(imput, torn, tauler);
            mostrarTauler(tauler);
            resultat = comprovaResultat(tauler);
            torn = cambiarTorn(torn);


        }
    }

    public static void inicialitzarPartida() {
        tauler = new VALOR[3][3];
        for (int i = 0; i < tauler.length; i++) {
            for (int j = 0; j < tauler[0].length; j++) {
                tauler[i][j] = VALOR.BUIDA;
            }
            resultat = RESULTAT.EN_JOC;
            torn = TORN.JUGADOR_A;
            numTirades = 0;
        }

    }

    public static void mostrarTauler(VALOR[][] t) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[0].length; j++) {
                System.out.print("|");
                switch (t[i][j]) {
                    case BUIDA:
                        System.out.print(" ");
                        break;
                    case CERCLE:
                        System.out.print("O");
                        break;
                    case CREU:
                        System.out.print("X");
                        break;
                }
                if (j == t[0].length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
        }
    }

    public static boolean partidaAcabada() {
        return (numTirades == 9 || resultat != RESULTAT.EN_JOC);

    }

    public static void ferTirada(Scanner input, TORN torn,VALOR [][] T){
        int f,c;
        System.out.println("JUGADOR: "+ torn);
        do {
            System.out.print("Indic la fila: ");
            f = input.nextInt();

            System.out.print("Indic la columna: ");
            c = input.nextInt();
        } while (!tiradaValida(f,c,tauler));

        tauler [f][c]= torn==(TORN.JUGADOR_A)? VALOR.CREU : VALOR.CERCLE;
        numTirades++;

    }

    public static boolean tiradaValida(int f, int c , VALOR [][] t){
        return (f>=0 && f<3 &&
            c>=0 && c<3 &&
        t[f][c]== VALOR.BUIDA);

    }

    public static RESULTAT comprovaResultat(VALOR [][] t){
        boolean guanyaF = false;

        for (int f=0; f<t.length;f++) {
            if (    t[f][0] == t[f][1] &&
                    t[f][1] == t[f][2] &&
                    t[f][0] != VALOR.BUIDA) {
                guanyaF = true;
            }
        }
        boolean guanyaC = false;

        for (int c=0; c<t.length;c++) {
            if (    t[0][c] == t[1][c] &&
                    t[0][c] == t[2][c] &&
                    t[0][c] != VALOR.BUIDA) {
                guanyaC = true;
            }
        }

        boolean guanyaDD = false;

        if (    t[0][0] == t[1][1] &&
                t[1][1] == t[2][2] &&
                t[0][0] != VALOR.BUIDA) {
            guanyaDD = true;
        }

        boolean guanyaDA = false;
        if (    t[2][0] == t[1][1] &&
                t[1][1] == t[0][2] &&
                t[2][0] != VALOR.BUIDA) {
            guanyaDD = true;
        }




        if (guanyaF || guanyaC || guanyaDD || guanyaDA) {
            return (torn == TORN.JUGADOR_A) ? RESULTAT.GUANYADOR_A :RESULTAT.GUANYADOR_B;
        }else {
            return RESULTAT.EN_JOC;
        }
    }

    public static TORN cambiarTorn(TORN torn) {
        if (torn == TORN.JUGADOR_A) {
            return TORN.JUGADOR_B;

        } else {
            return TORN.JUGADOR_A;
        }
    }







}
