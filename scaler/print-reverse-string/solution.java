import java.lang.*;
import java.util.*;

public class Main {
    public static void pp(String A){
        if(A.length()==1){
            System.out.print(A.charAt(0));
            return;
        }
        pp(A.substring(1));
        System.out.print(A.charAt(0));
    }
    public static void main(String[] args) {
        // YOUR CODE GOES HERE
        // Please take input and print output to standard input/output (stdin/stdout)
        // DO NOT USE ARGUMENTS FOR INPUTS
        // E.g. 'Scanner' for input & 'System.out' for output
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        pp(input);
    }
}
