package Arrays;

public class N_potencies {

    static void main() {
        int[] num = {2, 4, 6, 8};
        ExArrays.imprimirArrayI(nPotenci(num));

    }



    public static int [] nPotenci ( int [] num){
        for (int i = 0; i < num.length; i++) {
            num[i] = num[i] * num[i];
    }
        return num;
    }
}
