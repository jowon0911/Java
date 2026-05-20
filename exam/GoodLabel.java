package exam;

public class GoodLabel {
	public static void main(String[] args) {
		// outer 라는 이름의 라벨을 바깥쪽 for문에 붙임
		outer:
		for(int i = 0; i <= 3; i++) {
			for(int j = 1; j <= 3; j++) {
				if( i ==2 && j == 2) {
					System.out.println("조건 만족! 전체 반복문을 종료합니다.");
					break outer;
				}
				System.out.println("i: " + i + ", j: " + j);
			}
		}
		System.out.println("--- 프로그램 종료 ---");
	}
}
