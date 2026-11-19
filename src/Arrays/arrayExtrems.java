package Arrays;

public class arrayExtrems {
    static void main() {  //agafar el major y el menor de un array i el ficam a un array de 2 caselles 0=minim 1=maxim
        int[] numero = {1, 44, 77};

        Imprimir.ArrayInt(aExtrems(numero));
    }



    public static int [] aExtrems (int [] numeros) {

        for (int i = 0; i < numeros.length-1; i++) {

                  if (numeros[i] > numeros[i + 1]) {
                     int temp = numeros[i];
                    numeros[i] = numeros[i + 1];
                     numeros[i + 1] = temp;
                  }
        }

        int [] extrems = new int[2];

        extrems[0] = numeros[0];
        extrems[1] = numeros[numeros.length-1];

        return extrems;
    }
}

