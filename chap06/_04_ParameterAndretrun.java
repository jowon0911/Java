package chap06;

public class _04_ParameterAndretrun {
	
	public static int getPower(int number) {
		int result = number * number;
		return result;
	}
	
	public static int getPowerByExp(int number, int exponent) {
		int result = 1;
		for (int i=0; i<exponent; i++) {
			result = result * number;
		}
		return result;
	}
	
	public static void main(String[] args) {
		int num = getPower(6);
		System.out.println(num);
		
		num = getPower(11);
		System.out.println(num);
		
		num = getPowerByExp(4, 3);
		System.out.println(num);
		
		System.out.println(getPowerByExp(6, 4));
		
		System.out.println(getPowerByExp(3, 2) + getPowerByExp(4, 4));
	}
}
