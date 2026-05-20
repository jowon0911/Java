package chap_01;

public class _07_TypeCasting {
	public static void main(String[] args) {
		// int to float, double
		int score = 93;
		System.out.println(score);
		System.out.println((float) score);
		System.out.println((double) score);
		
		int number = 97;
		double number_d;
		number_d = number;	// int를 double로 자동형변환 후 값을 대입함.
		
		// float, double to int
		float score_f = 93.3F;
		double score_d = 98.8;
		System.out.println((int) score_f);
		System.out.println((int) score_d);
		// 큰 데이터 타입에서 작은 데이터 타입으로 형변환시 값이 손실이 일어남.
		
		double number2 = 98.8;
		int number2_i;
		number2_i = (int)number2; // double에서 int는 자동형변환 안됨. 개발자가 직접 명시해야 줘야 함.
		
		// 정수 + 실수 연산
		System.out.println(93 + 98.9);
		score = 93 + (int)98.8;
		// 93 + 98.9 은 double형
		System.out.println(score);
		
		score_d = 93 + 99.8;
		// 93 + 98.8
		// 83.0 + 98.8
		// 191.8
		
		// 숫자를 문자열로 변환
		String s1 = String.valueOf(93);	// 93 - > 95
		String s2 = String.valueOf('a');
		System.out.println(s1 + ", " + s2);
		
		// 문자열을 숫자로 변환
		int num1 = Integer.parseInt("93");
		double num2 = Double.parseDouble("98.8");
		System.out.println(num1 + num2);
		
		int error = Integer.parseInt("java");
		System.out.println(error);
	}
}
// 형변환(Type Casting)
// - 변수의 데이터타입을 변환하는 과정
// - 자동 형변환: 작은 데이터 타입 -> 큰 데이터 타입
// - 수동 형변환: 큰 데이터 타입 -> 작은 데이터 타입

//	1		 2		 4		 8
// byte -> short -> int -> long -> float -> double
//			char -> int -> long -> float -> double
// 기본데이터 타입 : 정수 (int), 실수 (double)