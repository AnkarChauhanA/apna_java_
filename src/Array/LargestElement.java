package Array;

public class LargestElement {
    public static  int findLargest(int[]  num){
        int maximum =Integer.MIN_VALUE;
        int minimum =Integer.MAX_VALUE;
        for(int i=0; i<num.length; i++){
            if(maximum < num[i]){
                maximum =num[i];
            }
            if(minimum> num[i]){
                minimum =num[i];
            }
        }
        System.out.println("min value is " + minimum);
        return maximum;
    }
    public static void main(String[] args) {
        int[] numbers ={1,2,3,4,56, 2, 6};
        System.out.println("largest number in thearray is  : " + findLargest(numbers));
    }
}
