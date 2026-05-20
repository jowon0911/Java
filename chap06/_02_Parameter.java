package chap06;

public class _02_Parameter {
	// 전달 값이 1개인 메소드
	public static void power(int number) {
		int result = number * number;
		System.out.println(number + "제곱은" + result);
	}	
	
	// 전달값이 2개인 메소드
	public static void powerByExp(int number, int exponent) {
		int result = 1;
		for (int i=0; i<exponent; i++) {
			result = result + number;
		}
		System.out.println(number + " 의" + exponent + "제곱은 " + result);
	}
	
	public static void main(String[] args) {
		power(3);
		
		powerByExp(2, 3);
		powerByExp(4, 4);
	}
}
