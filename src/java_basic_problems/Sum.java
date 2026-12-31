package java_basic_problems;

import java.math.BigDecimal;
import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number : ");
		BigDecimal a = sc.nextBigDecimal();
		System.out.println("Enter the second number : ");
		BigDecimal b = sc.nextBigDecimal();
		System.out.println("result:-" + a.add(b));
	}

}
