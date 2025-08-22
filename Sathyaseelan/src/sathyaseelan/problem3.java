package sathyaseelan;
import java.util.*;
public class problem3 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		 int a = sc.nextInt();
	        int b;
	        if (a% 2==0) {
	            b=(a-1)*2-1;   
	        } else {
	            b=a*2-1;       
	        }
	        for (int i=1;i<=b;i+=2) {
	            if (i+2>b) {
	                System.out.print(i);
	            } else {
	                System.out.print(i+",");
	            }
	        }
	}

}
