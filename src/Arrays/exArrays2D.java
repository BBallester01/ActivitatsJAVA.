package Arrays;

public class exArrays2D {

    static void main() {

        float [][] notes = {
                {4.5f,5,2,9.5f},
                {7.2f,6,5,9.5f},
                {9.1f,5,8,9.5f}
        };

        for (int i=0; i< notes.length; i++){ //FILES
            System.out.printf("[%d]: \t",i);
            for (int j=0; j<notes[0].length;j++){
                System.out.printf("%f\t",notes [i][j]);
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();


        for (int j=0; j<notes[0].length;j++){ // COLUMNES
            System.out.printf("[%d]: \t",j);

            for (int i=0; i< notes.length; i++){
                System.out.printf("%f\t",notes [i][j]);
            }
            System.out.println();
        }
    }


}

