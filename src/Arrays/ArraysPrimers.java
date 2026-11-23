package Arrays;
//es primo o no?
public class ArraysPrimers {


    static void main() {

    }

    public static int [] arratPrimers(int q){ //q=quants
        int [] array = new int [q];
        int n = 2;

        int trobats = 0;
        while (trobats < q){
            while(!esPrimer(n)){
                n++;
            }
            array[trobats]=n;
            trobats++;
            n++;
        }
        return array;
    }



    public static boolean esPrimer (int n){
        int x =n--;
        while(n%x!=0){
            x--;
        }
        return (x==1);
    }
}
