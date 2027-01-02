package java_basic_problems;

import java.math.BigDecimal;
import java.util.Scanner;

public class Circle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Radius:::: ");
		
		BigDecimal r = sc.nextBigDecimal();
		BigDecimal PI = BigDecimal.valueOf(Math.PI);
		BigDecimal area = PI.multiply(r.pow(2));
		BigDecimal perimeter = (BigDecimal.TWO).multiply(PI.multiply(r));
		System.out.println("Area::: "+area +"  Perimeter:::: "+perimeter);
		
	}

}
