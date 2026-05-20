package exam;

public class TapDownExample {
	// [1단계] 문제 정의: 사용자의 이름을 입력받아 인사하는 프로그램
	
	public static void main(String[] args) {
		// [2단계] 기능 분해: 큰 기능을 하위 기능(메소드)들로 나눔
		String name = getName(); // 이름 가져오기
		sayHello(name); 		 // 인사하기
	}
	
	// [3단계] 상세 논리 설계: 각 모듈이 어떻게 동작할지 구체적으로 작성
	public static String getName() {
		return "자바학생";
	}
	
	// [4단계] 구현 및 검증: 실제 코드로 변환하고 테스트 진행
	public static void sayHello(String name) {
		System.out.println("안녕하세요, " + name + "님!");
	}
}
