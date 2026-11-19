package Arrays;

public class funcionsArrays2 {

    static void main() {
        int [] a = {8,7,6,5};
        int [] b=  {1,2,3,4};

        ordenarArrays(a);
        Imprimir.ArrayInt(a);
        System.out.println("son iguals? "+ sonIguals(a,b));
        Imprimir.ArrayInt(suma2Arrays(a,b));
        System.out.println();
        Imprimir.ArrayInt(zipArrays(a,b));
        System.out.println();

    }
    public static boolean sonIguals (int [] a, int [] b){
        if (a.length!= b.length){
            return false;
        }else{
            for (int i =0; i < a.length; i++){
                if (a[i]!= b[i]){
                    return false;
                }
            }
             return true;
        }
    }
    public static int [] suma2Arrays (int [] a , int [] b){
        int [] array = new int [a.length];
        for (int i =0; i < a.length; i++) {
            array[i] = a[i] + b[i];
        }
        return array;
    }
    public static int [] condandenarArrays(int [] a , int [] b){
        int [] array = new int [b.length + a.length];

        for (int i =0; i < a.length; i++) {
            array[i] = a[i];
        }
        for (int i =0; i < b.length; i++) {
            array[i+a.length] = b[i];
        }

        return array;

    }
    public static int [] zipArrays(int [] a , int [] b){
        int [] array = new int [b.length + a.length];

        for (int i =0; i < array.length; i++) {
          if (i%2==0){
              array[i] = a[i/2];
          }else{
              array[i] = b[i/2];
          }
        }
        return array;

    }
    public static void ordenarArrays(int [] a){

        boolean canvis;
        do {
            canvis = false;
            for (int i = 0; i < a.length-1; i++) {
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    canvis = true;
                }
            }
        }while (canvis);
    }
    //agafar el major y el menor de un array i el ficam a un array de 2 caselles 0=minim 1=maxim


}

