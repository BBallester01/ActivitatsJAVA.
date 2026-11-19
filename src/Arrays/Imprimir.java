package Arrays;

public class Imprimir {
    static void main(String[] args) {
    }

    public static void Array(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]: %s%n", i, array[i]);
        }
    }
    public static void ArrayInt (int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]: %s%n", i, array[i]);
        }
    }

    public static void Array2Dfiles(int [][] array){
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]: \t", i);
            for (int j = 0; j < array[0].length; j++) {
                System.out.printf("%d\t", array[i][j]);
            }
            System.out.println();
        }
    }


    public static void Array2Dcolumnes(int [][] array){

        for (int j=0; j<array[0].length;j++) {
            System.out.printf("[%d]: \t", j);

            for (int i = 0; i < array.length; i++) {
                System.out.printf("%d\t", array[i][j]);
            }
            System.out.println();
        }
    }

    public static void ArrayDiagonal (float [] [] array){
        for (int i=0; i<array.length;i++){
            System.out.printf("%f\t", array [i][i]);
        }
    }


}
