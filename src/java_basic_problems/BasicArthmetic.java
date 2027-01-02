package java_basic_problems;

import java.math.BigDecimal;
import java.util.Scanner;

public class BasicArthmetic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:::: ");
		BigDecimal a = sc.nextBigDecimal();
		BigDecimal b = sc.nextBigDecimal();
		try {
		System.out.println("Addition:::: "+a.add(b)+"  subtraction:::: "+a.subtract(b)+"  multiplication::: "+a.multiply(b)+"  division::: "+a.divide(b,2));
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
