package java_basic_problems;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Divide {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("first number:::");
		BigDecimal a  = sc.nextBigDecimal();
		System.out.println("second number:::");
		BigDecimal b  = sc.nextBigDecimal();
		
		try {
			BigDecimal c = a.divide(b,2,RoundingMode.HALF_UP);
			System.out.println("result ::::: "+c);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
