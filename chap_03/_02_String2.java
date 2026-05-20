package chap_03;

public class _02_String2 {
	public static void main(String[] args) {
		String s = "I like Java and Python and C.";
		
		// 문자열 변환
		System.out.println(s.replace(" and", ","));		// "and"를 ","로 변환
		System.out.println(s.substring(7));				// 인덱스 7부터 끝까지 자르기
		System.out.println(s.substring(s.indexOf("Java")));		// Java의 시작 인덱스 값을 기준으로 끝까지 자르기
		System.out.println(s.substring(s.indexOf("Java"), s.indexOf(".")));	// 앞에 옵션은 이상으로 포함되고, 뒤에 옵션은 미만으로 포함되지 않는다
		System.out.println(s.substring(7, 28));	// J 는 7, . 은 28 여기서 7(J)은 출력에 포함이 되고, 28(.)은 출력에 포함되지 않는다.
		
		// 공백 제거
		s = "      I love Java.      ";
		System.out.println(s);
		System.out.println(s.trim());
		
		// 문자열 정리
		String s1 = "Java";
		String s2 = "Python";
		System.out.println(s1 + s2);
		System.out.println(s1+ ", " + s2);
		System.out.println(s1.concat(", ").concat(s2));
		
	}
}
