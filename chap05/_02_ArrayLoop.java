package chap05;

public class _02_ArrayLoop {
	public static void main(String[] args) {
		// 1. 배열 선언 및 할당
		String[] coffees = {"아메리카노", "카페모카", "라떼", "카푸치노", "에스프레소"};
		
		for (int i=0; i<5; i++) {
			System.out.println(coffees[i] + " 하나");
		}
		System.out.println("주세요.");
		
		System.out.println("-------------------------");
		// 2. 배열의 길이를 활용하여 반복문 작성
		for(int i=0; i<coffees.length; i++) {
			System.out.println(coffees[i] + " 하나");
		}
		System.out.println("주세요");
		
		System.out.println("-------------------------");
		
		// 3. 향상된 for문 (for-each)
		// 배열에서 값을 하나씩 꺼내주는 방식
		// 인덱스가 필요 없는 경우 가장 간단하고 직관적
		// 배열 전체를 순화할 때 유용
		for (String coffee : coffees) {
			System.out.println(coffee + " 하나");
		}
		System.out.println("주세요.");
		
	}
}
