package exam;

public class BasicStructure {

	public static void main(String[] args) {
		// 1. 순차 구조: 위에서 아래로 순서대로 진행
		System.out.println("--- 프로그램 시작 ---");
		int number = 10;
		
		// 2. 선택 구조: 조건에 따라 실행 경로를 선택(if-else)
		if(number % 2 == 0) {
			System.out.println(number + "는 짝수입니다.");
		} else {
			System.out.println(number + "는 홀수입니다.");
		}
		
		// 3. 반복 구조: 조건을 만족할 때까지 되풀이(for)
		System.out.println("1부터 3까지 출력: ");
		for(int i = 0; i <= 3; i++) {
			System.out.print(i + " ");
			
		}
	}
}
