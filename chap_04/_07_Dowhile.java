package chap_04;

// dowhile문은 조건과 관계없이 최소 한 번은 실행되는 반복문이다.
// 조건은 반복문 끝에서 검샇ㅁ로 초기 조건이 false여도 무조건 한 번은 실행된다.
public class _07_Dowhile {
	public static void main(String[] args) {
		int distance = 25;
		int move = 0;
		int height = 2;
		
		while (move + height < distance) {
			System.out.println("발차기를 계속합니다.");
			System.out.println("현재 이동 거리: " + move );
			move += 3;
		}
		System.out.println("도착했습니다.");
		
		System.out.println("----------------------");
		
		move = 0;
		height = 25;
		while (move + height < distance) {
			System.out.println("발차기를 계속합니다.");
			System.out.println("현재 이동 거리: " + move );
			move += 3;
		}
		System.out.println("도착했습니다.");
		
		// do-while문 사용
		
		do {
			System.out.println("발차기를 계속합니다.");
			System.out.println("현재 이동 거리: " + move );
			move += 3;
		} while(move + height < distance);
		
		System.out.println("도착했습니다.");
	}
}
