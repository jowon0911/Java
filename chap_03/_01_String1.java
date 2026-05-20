package chap_03;

public class _01_String1 {
	public static void main(String[] args) {
		String s = "I like Java and Python and C.";
		System.out.println(s);
		
		// 문자열의 길이
		System.out.println(s.length()); // 빈 칸 포함하여 29
		// Class이름.메소드 이름 -> 해당 메소드를 실행할 수 있다.
		// s 는 String 타입이므로 String 클래스라고 볼 수 있고, 그 안에 있는 length 메소드를 호출하기 위해서
		// s.length() 와 같이 사용한다.
		
		// 대소문자 변환
		System.out.println(s.toUpperCase()); // 대문자
		System.out.println(s.toLowerCase()); // 소문자
		
		// 포함 관계
		System.out.println(s.contains("Java")); 	// 포함된다면 true
		System.out.println(s.contains("C#"));		// 포함되지 않으면 false
		System.out.println(s.indexOf("Java"));		// indexOf는 문자열(Java)이 처음 등장하는 위치값을 반환
		System.out.println(s.indexOf("C#"));		// 문자열이 없는 경우에는 -1 반환
		System.out.println(s.indexOf("and"));		// 단어가 여러개일 경우 처음 일치하는 위치값을 반환
		System.out.println(s.lastIndexOf("and"));	// 일치하는 단어 중 가장 마지막 단어의 위치값을 반환
		System.out.println(s.startsWith("I like"));	// 이 문자열(I like)로 시작하면 true
		System.out.println(s.startsWith("I love"));	// 이 문자열(I love)로 시작하지 않으면 false
		System.out.println(s.endsWith("."));	// 이 문자열(.)으로 끝나므로 true
		System.out.println(s.endsWith("!"));	// 이 문자열(!)로 끝나지 않아서 false
		
	}	
}
