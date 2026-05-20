package chap06;

public class _06_Overloading1 {
	
	public static int getPower(int number) {
		return getPower(number, 2);
	}
	
	public static int getPower(String number) {
		int num = Integer.parseInt(number);
		return getPower(num, 2);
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
		System.out.println(getPower(5, 3));
	}
}
