
import java.util.Scanner;
public class recurssion {
    static void printNumbers(int n) {
        if (n == 0) {
            return;
        }
        printNumbers(n - 1);
        System.out.print(n + " ");
    }
    static void decreasenum(int n){
        if(n==0){
            return ;
        }
        System.out.print(n +" ");
        decreasenum(n - 1);
    }
    static void evenum(int n){
         if (n == 0) {
            return;
        }

        evenum(n - 1);

        if (n % 2 == 0) {
            System.out.print(n + " ");
        }
    }
    static void oddnum(int n){
        if(n==0){
            return ;
        }
        oddnum(n-1);
        if(n%2!=0){
            System.out.print(n+" ");
        }
    }
      public static int sum(int n) {
        if (n == 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

      public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }

        return n * factorial(n - 1);
    }

     static String revstr(String s){
        if(s.length()==0){
            return s;
        }
        return revstr(s.substring(1)+s.charAt(0));
     }
    static boolean palindrome(String str, int start, int end){
        if(start>end){
            return false;
        }
        if(str.charAt(start)!= str.charAt(end)){
            return false;
        }
        return true ;
    }
    static long reverseNumber(long n, long reversed) {
        if (n == 0) return reversed;
        return reverseNumber(n / 10, reversed * 10 + n % 10);
    }
    static int sumDigits(int n) {
        if (n == 0) return 0;
        return n % 10 + sumDigits(n / 10);
    }
    static int productDigits(int n) {
        if (n == 0) return 0;
        if (n < 10) return n;
        return (n % 10) * productDigits(n / 10);
    }
    static int countDigits(int n) {
        if (n < 10) return 1;
        return 1 + countDigits(n / 10);
    }
    static long power(long a, int b) {
        if (b == 0) return 1;
        return a * power(a, b - 1);
    }
    static void printFibonacci(int n, long first, long second) {
        if (n <= 0) return;
        System.out.print(first + " ");
        printFibonacci(n - 1, second, first + second);
    }
}



   