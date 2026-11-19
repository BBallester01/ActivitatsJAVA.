package Arrays;

public class funcionsArrays4 {

    static void main() {
        int[][] a = {{3, 5, 0, 6},
                     {0, 0, 1, 0},
                     {7, 0, 1, 7}
       };
        int [][] b ={{7, 5, 10, 4},
                     {10,10, 9, 10},
                     {3, 10, 9, 3}
        };
        int k = 3;
        int [][] suma = sumaArray2d(a,b);

        Imprimir.Array2Dfiles(producteEscalar(suma,k));
        System.out.println();
        Imprimir.Array2Dfiles(suma);
        System.out.println();
        imprimirPosicions(a,3,6);
    }
    public static int [][] producteEscalar (int[][] a, int k){
        int [][] array = new int [a.length][a[0].length];
                                // files      columnes

        for (int i=0; i<array.length;i++){
            for (int j=0; j<array[0].length;j++){
                array[i][j]= k*a[i][j];
            }
        }
        return array;
    }

    public static int [][] sumaArray2d (int[][] a, int[][]b){
        int [][] array = new int [a.length][a[0].length];
        for (int i=0; i<array.length;i++){
            for (int j=0; j<array[0].length;j++){
                array[i][j]= a[i][j] + b [i][j];
            }
        }
        return array;
    }
    public static boolean igualsArray2d (int[][] a, int [][] b){
        if (a.length!=b.length|| a[0].length!= b[0].length){
            return false;
        }else{
            for (int i=0; i<a.length;i++){
                for (int j=0; j<a[0].length;j++){

                    if (a[i][j] != b[i][j]){
                        return false;
                    }else{
                        return true;
                    }


                }
            }
        }
        return true;
    }

    public static int majorArray2d (int [][]a){
        int max = a [0][0];
        for (int i = 0; i < a.length; i++){
            for (int j = 0 ; j < a[0].length; j++){
                if (a[i][j] > max){
                  max = a[i][j];
                }
            }
        }
        return max;
    }

    public static void imprimirPosicions(int[][]array, int a ,int b){ //a<b
        for (int i = 0 ; i<array.length;i++){
            for (int j=0; j<array[0].length;j++){
                if (array[i][j]>= a && array[i][j]<=b){
                    System.out.printf("[%d][%d]: %d.%n",i,j,array[i][j]);

                }
            }
        }
    }

    public static int [][] matriuIdentitat(int n){
        int [][] array = new int [n][n];
        for (int i = 0 ; i<array.length;i++){
            array [i][i] = 1 ;
        }
            return array;
    }
}
