package Array;

public class BinarySearch {
    public static  int searchNumber(int[] numbers, int key){
        int start=0; int end = numbers.length-1;

        //loop chala lete hai
        while(start<=end){
            int mid = (start + end)/ 2;

            //match found
            if(numbers[mid] == key){
                return mid;
            }
            if(numbers[mid] < key){
                start = mid +1;
            }else{
                end = mid-1;
            }
        }
        return  -1;
    }
    public static void main(String[] args) {
        int[] array = {2,4,6,8,10,12,14};
        int key = 100 ;
        System.out.println("number found at index " +searchNumber(array, key));
    }
}
