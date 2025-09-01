package Array;

public class ArrayLinearSearch {
    public static int arraySearch(int[] num, int key){
        for(int i=0; i<num.length; i++){
            if(num[i] == key){
                return  i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10,12,14,16};
        int key =10;
        int index =arraySearch(arr,key);
        if(index == -1){
            System.out.println("NOT found");
        }else{
            System.out.println("found at index " + index);
        }
    }}
