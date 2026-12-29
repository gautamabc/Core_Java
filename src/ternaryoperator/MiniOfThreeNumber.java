package ternaryoperator;

public class MiniOfThreeNumber {
     public static void main(String[] args) {
    	 int a = 9;
    	 int b= 7;
    	 int c = 10;
    	 
    	 //ternary condition
    	 int result = a < b ? (a < c ? a : c) : (b < c ? b : c);
    	 System.out.println(result);
     }
}
