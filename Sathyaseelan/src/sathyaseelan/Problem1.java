package sathyaseelan;
import java.util.*;
public class Problem1 {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		Double a=sc.nextDouble();
		Double b=sc.nextDouble();
		String operator=sc.next();
		Double c=0.0;
		if(operator.equals("+")) {
			c=a+b;
		}
		else if(operator.equals("-")) {
			c=a-b;
		}
		else if(operator.equals("*")) {
			c=a*b;
		}
		else if(operator.equals("/")) {
			if(b!=0) {
				c=a/b;
			}
		}
		else {
			System.out.println("Invalid Operator");
			return;
		}
		System.out.println("result= "+c);
	}
}
