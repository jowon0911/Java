package chap_01;

public class _05_VariableNaming {

	public static void main(String[] args) {
		// 입국신고서(여행)
		String nationality = "대한민국";			// 국적
		String firstName = "길동";				// 이름
		String lastName = "홍";					// 성
		// 1. 저장할 값에 어울리는 의미 있는 이름을 변수명으로 정해야 한다.
		// 2. 소문자로 시작하고, 여러 단어가 결합될 경우 각 단어의 첫 글자를 대문자로 한다.
		String deteOfBirth = "2001-12-31";		// 생년월일
		String residentialAddress = "힐튼호텔";	// 체류지
		String purposeOfVisit = "관광";			// 입국 목적
		String flightNo = "KE657";				// 항공 편명
//		String 2flightNo = "KE657";  -> 오류 발생, 변수이름은 숫자로 시작할 수 없다.
		String flightNO2 = "KE657"; 
		String _flightNo = "KE657";				// 변수이름을 밑줄(_)로 시작할 수 있다.
		
		int accompany = 3;
		int lengthOfStay = 6;
		
		String item1 = "수영복";
		String item2 = "스노쿨링 장비";
		
//		String 3item = "선글라스";		// 복습. 변수이름은 숫자로 시작할 수 없다.
		String _3item = "선글라스";	// 복습. 밑줄(_)로 시작하는 것은 가능하다/
		
		// 프로그램의 흐름을 위해 사용되는 간단한 변수
		int i = 0;
		String s = "";
		String str = "";
		
		// 절대 변하지 않는 상수는 대문자로 선언
		final String CODE = "KR";
	}

}
