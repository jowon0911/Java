package chap_03;

public class _05_Quiz {

	public static void main(String[] args) {
		String id = "901231-1234567";	// 주민등록번호 13자리
		
		// 문제
		// 주민등록번호 문자열에서 생년월일과 성별을 나타내는 1자리 포함하여 출력하시오.
		// 901231- - > 091231-1
		System.out.println(id.substring(0,8));
		
		System.out.println(id.substring(0, id.indexOf("-") + 2));
	}

}
