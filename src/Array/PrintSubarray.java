package Array;

public class PrintSubarray {
    public static void main(String[] args) {
        int[] array={2,4,6,8,10};
        subarray(array);
    }
    public static void subarray(int[] numbers){
        //outer loop
        for(int i=0; i<numbers.length; i++){
//            int count =i;
            for(int j=0; j<numbers.length; j++){
//                int end =j;
                for(int k=i; k<=j; k++){
                    System.out.print(numbers[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
