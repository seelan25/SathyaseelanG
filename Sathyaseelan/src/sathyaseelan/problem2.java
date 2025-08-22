package sathyaseelan;
import java.util.*;
public class problem2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		for(int i=1;i<=a;i++) {
			int b=2*i-1;
			if(i==a) {
				System.out.print(b);
			}
			else {
				System.out.print(b+",");
			}
		}
		
	}

}
