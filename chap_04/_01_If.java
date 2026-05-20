package chap_04;

public class _01_If {

	public static void main(String[] args) {
		// 조건문 if
		int hour = 15;
		
		// if 문 내에서 하나의 문장을 실행할 때는 { } 생략 가능
		if (hour < 14)
			System.out.println("아이스 아메리카노 +1");
		
		// 예전에는 if 문 내에서 2개 이상의 문장을 실행할 때는 { } 없으면 오류가 발생함.
		// 현재는 { }가 없을 경우 첫 문장만 if 내의 실행문으로 인정함.
		// 따라서 조건문 내의 명령문을 2개 이상 사용하고 싶을 땐 반드시 { }를 사용해야 함.
		if (hour < 14) {
			System.out.println("아이스 아메리카노 +1");
			System.out.println("샷추가");
		}
		
		System.out.println("커피 주문 완료 #1");
		
		// 오후 2시 이전, 모닝커피를 마시지 않은 경우에 아이스 아메리카노 +1
		// morningCoffee == false와
		// !morningCoffee 같다
		hour = 10;
		boolean morningCoffee = true;
		if (hour < 14 && morningCoffee == false) {
			System.out.println("아이스 아메리카노 +1");
		}
		System.out.println("커피 주문 완료 #2ㄴ");
		
		// 오후 2시 이후거나 모닝 커피를 마신 경우 아이스 아메리카노(디카페인) +1
		hour = 15;
		morningCoffee = true;
		if (hour < 14 || morningCoffee) {
			System.out.println("아이스 아메리카노(디카페인) +1");
		}
		System.out.println("커피 주문 완료 #3");
	}

}
