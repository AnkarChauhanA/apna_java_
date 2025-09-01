package Array;

public class ReverseArray {
    public static void main(String[] args) {
        int[] array ={2,4,6,8,10};
        reverse(array);
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
    public static void reverse(int[] num){
        int start =0;
        int end = num.length-1;

        while(start < end){
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;
            start++;
            end --;
        }
    }
}
