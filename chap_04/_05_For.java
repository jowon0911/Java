package chap_04;

public class _05_For {
	public static void main(String[] args) {
		// 반복문을 쓰지 않는 경우
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		System.out.println("어서오세요. 성일정보고입니다.");
		
		// 반목문 사용
		for (int i = 0; i < 7; i++) {
			System.out.println("환영합니다. 성일정보고입니다.");
		}
		
		// 짝수만 출력
		for (int i=0; i<11; i+=2) {
			System.out.println(i);
		}
		// 홀수만 출력
		for (int i=1; i<11; i+=2) {
			System.out.println(i);
		}
		// 거꾸로 출력
		for (int i=5; i>0; i--) {
			System.out.println(i);
		}
		// 1부터 10까지의 합 출력
		int sum = 0;
		for (int i = 1; i<10; i++) {
			sum = sum + i;
			System.out.println("현재까지 총합은 " + sum + "입니다.");
		}
		System.out.println("1부터 10까지의 모든 수의 총합은 " + sum + "입니다.");
	}
}
