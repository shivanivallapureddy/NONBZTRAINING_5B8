package demo;
import java.util.Scanner;
public class Revtrianglenum {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter starting number: ");
	        int n = sc.nextInt();

	        for (int i = n; i >= 1; i--) {

	            for (int j = 0; j < n - i; j++) {
	                System.out.print(" ");
	            }

	            for (int j = 1; j <= i; j++) {
	                System.out.print(i + " ");
	            }

	            System.out.println();
	        }

	        sc.close();
	    }
	
	    
	}

