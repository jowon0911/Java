package chap_02;

public class _04_Operator4 {

	public static void main(String[] args) {
		// 논리 연산자
		boolean 김치찌개 = false;
		boolean 계란말이 = true;
		boolean 제육볶음 = true;
		
		// 괜찮은 식당이 될려면 세 메뉴 중 적어도 1개는 팔아야 한다.
		// OR 조건 : 단 하나만 true 이면 전체 결과가 treu가 된다.
		System.out.println(김치찌개 || 계란말이 || 제육볶음);
		
		// 최고의 식당이 될려면 세 메뉴가 모두 팔아야 한다
		// AND 조건 : 전부 true 여야만 전체 결과 true가 된다
		System.out.println(김치찌개 && 계란말이 && 제육볶음);
		
		// AND연산(&&)
		System.out.println((5 > 3) && (3 > 1));	// 둘 다 true 여서 결과가 true
		System.out.println((5 > 3) && (3 < 1));	// 뒤에 연산이 false 이므로 결과가 false
		System.out.println((5 < 3) && (3 > 1));	// 앞에서 연산이 false 이므로 뒤에 연산은 실행되지 않고 결과는 false
		
		// OR연산 (||)
		System.out.println((5 > 3) || (3 > 1)); // 앞에 연산이 true 이므로 뒤에 연산은 실행도 하지 않고 결과는 true
		System.out.println((5 > 3) && (3 < 1));	// 앞에 연산이 true 이므로 뒤에 연산은 실행도 하지 않고 결과는 true
		System.out.println((5 < 3) && (3 < 1));	// 앞에 연산과 뒤에 연산 모두 false 이므로 결과는 false
		// 논리 부정 연산자(!), NOT연산
		System.out.println(!true);
		System.out.println(!false);
		System.out.println(!(5 == 5));
		System.out.println(!(5 == 3));
		
		
	}

}
