package chap06;

public class _05_Overloading {
	// 메소드 오버로딩이란?
	// 동일한 이름의 메소드를 전달값(매개변수)의 타입이나 개수에 따라 다르게 정의하는 것
	
	// 오버로딩 되는 조건?
	// 매개변수의 타입이 다르면 된다.
	// 매개변수의 개수가 다르면 된다.
	
	public static int getPower(int number) {
		int result = number * number;
		return result;
	}
	
	public static int getPower(String strNum) {
		int number = Integer.parseInt(strNum); // 문자열을 숫자로 바꿔줌
		return number * number;
	}
	
	public static int getPower(int number, int exponent) {
		int result = 1;
		for (int i=0; i<exponent; i++) {
			result = result * number;
		}
		return result;
	}
	
	public static void main(String[] args) {
		System.out.println(getPower(6));
		System.out.println(getPower("4")); // 문자열을 숫자로 바꿔서 제곱을 구함.
		System.out.println(getPower(5, 3));
	}
}
