package chap_01;

public class _06_Constants {

	public static void main(String[] args) {
		final String KR_COUNTRY_CODE = "+82";
//		KR_COUNTRY_CODE = "+8282"; -> 오류 발생: 상수는 변경할 수 없음
		System.out.println(KR_COUNTRY_CODE);
		
		final double PI = 3.141592;
		final String DATE_OF_BIRTH = "2001-12-31";
		
	}

}


//	상수란?
//	- 한 번 값이 정해지면 변경할 수 없는 변수를 의미한다.
//	- final 키워드를 사용하여 선언한다.
//
//	상수의 특징
//	- 선언할 때 반드시 초기값을 할당해야 한다.
//	- final 이 붙은 변수는 한 번 값이 할당되면 변경할 수 없다.
//
//	상수의 네이밍 규칙
//	- 상수는 대문자로 작성한다.
//	- 여러 단어로 이루어진 경우 밑줄(_)로 구분하는 것이 관례이다.
//