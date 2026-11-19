package Arrays;

public class funcionsArrays {

    static void main() {
        int[] nums = {1, 44, 77};
        ExArrays.imprimirArrayI(subArray(nums,1,4));
        System.out.println();
        ExArrays.imprimirArrayI(reverseArray(nums));
    }
    public static int [] reverseArray (int [] nums){
        int [] array = new int [nums.length];
        for (int i=0; i<array.length; i++){
            array[i]=nums [nums.length-1-i];
        }
        return array;
    }

    public static int [] subArray (int []nums, int a,int b)
    {
        int [] array = new int [b-a+1];
        for (int i=0; i<array.length; i++) {
           array [i] = nums [a+i];
        }
        return array;
    }
}
