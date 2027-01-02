package java_basic_problems;

import java.math.BigDecimal;
import java.util.Scanner;

public class Multiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number::: ");
		BigDecimal  a = sc.nextBigDecimal();
		for( BigDecimal i = BigDecimal.ONE; i.compareTo(BigDecimal.TEN) <= 0; i= i.add(BigDecimal.ONE)) {
			System.out.println(a+" * "+i+" = "+a.multiply(i));
		}
	}

}
