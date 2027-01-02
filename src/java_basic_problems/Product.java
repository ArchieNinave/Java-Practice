package java_basic_problems;

import java.math.BigDecimal;
import java.util.Scanner;

public class Product {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("eneter two numbers:::: ");
		BigDecimal a = sc.nextBigDecimal();
		BigDecimal b = sc.nextBigDecimal();
		System.out.println("Result::::" +a.multiply(b));
		
	}
	
}
