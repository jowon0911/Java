package chap_04;

// while문은 조건이 참인 동안 반복해서 실행되는 반복문이다
// for문과 달리 반복 횟수가 명확하지 않을 때 자주 사용된다.
public class _06_While {
	public static void main(String[] args) {
		// 수영장에서 수영하는 상황
		int distance = 25;
		int move = 0;
		
		while (move < distance) {
			System.out.println("발차기를 계속 합니다.");
			System.out.println("현재 이동 거리 : " + move);
			move += 3;
		}
		System.out.println("도착하였습니다.");
		
		System.out.println("---------------------");
		
		move = 0;
		while (move < distance) {
			System.out.println("발차기를 계속 합니다.");
			System.out.println("현재 이동 거리 : " + move);
			move += 3; // move =+ 3; -> 증강 코드없음 -> 무한루프 발생
		}
		System.out.println("도착하였습니다.");
	}
}
