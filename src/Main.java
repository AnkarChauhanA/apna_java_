import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }
        int[] result = new int[N];
        Stack<Integer> stack = new Stack<>();

        // Traverse from right to left
        for (int i = N - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= A[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(A[i]);
        }

        // Print result
        for (int i = 0; i < N; i++) {
            System.out.print(result[i]);
            if (i != N - 1) System.out.print(" ");
        }
    }
}


//  5
//  [1 , 4 ,6 , 8 ,4 ]
//  [4  6  8  -1  -1]