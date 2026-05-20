package chap_02;

public class _01_Operator1 {

	public static void main(String[] args) {
		// 산술 연산자
		
		// 일반 연산
		System.out.println(4 + 2);
		System.out.println(4 - 2);
		System.out.println(4 * 2);
		System.out.println(2 / 4);	// 주의: 정수의 나눗셈으므로 정수의 결과값이 나온다.
		System.out.println(4 % 2);
		System.out.println(5 % 2);
		
		
		// 우선 순위 연상
		System.out.println(2 + 2 * 2); 		// 6 -> 기본 수학가 동일함.
		System.out.println((2+ 2 ) * 2);	// 8
		
		// 변수를 이용한 연산
		int a = 20;
		int b = 10;
		int c;
		
		c = a + b;
		System.out.println(c);
		
		c = a - b;
		System.out.println(c);
		
		c = a * b;
		System.out.println(c);
		
		c = a / b;
		System.out.println(c);
		
		c = a % b;
		System.out.println(c);
		
		// 증강 연산: ++, --
		int val;
		val = 10;
		System.out.println(val);	// 10
		System.out.println(++val);	// 11
		System.out.println(val);	// 11
		
		val = 10;
		System.out.println(val);	// 10
		System.out.println(val++);	// 10
		System.out.println(val);	// 11
		
		val = 10;
		System.out.println(val);	// 10
		System.out.println(--val);	// 9
		System.out.println(val);	// 9
		
		val = 10;
		System.out.println(val);	// 10
		System.out.println(val--);	// 10
		System.out.println(val);	// 9
		
		// 은행 대기번호 표
		int waiting = 0;
		System.out.println("대기 인원: " + waiting++);
		System.out.println("대기 인원: " + waiting++);
		System.out.println("대기 인원: " + waiting++);
		System.out.println("총 대기 인원: " + waiting);
		
		
	}

}
