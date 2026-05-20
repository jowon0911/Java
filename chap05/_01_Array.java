package chap05;

public class _01_Array {
	public static void main(String[] args) {
		// 배열은 같은 자료형의 데이터를 여러 개 저장할 수 있는 연속된 공간이다.
		
		String coffeeRoss = "아메리카노";
		String coffeeRachel = "카페모카";
		String coffeeChandler = "라떼";
		String coffeeMonica = "카푸치노";
		
		System.out.println(coffeeRoss + " 하나");
		System.out.println(coffeeRachel + " 하나");
		System.out.println(coffeeChandler + " 하나");
		System.out.println(coffeeMonica + " 하나");
		System.out.println("주세요");
		
		// 위와 같이 한 명단 하나의 주문을 각각의 변수롷 만들면, 인원이 늘어날수록 복잡해진다.
		// 같은 데이터 타입과 값의 성격이 유사하므로 배열을 이용하는 것이 훨씬 좋다.
		
		// 배열 선언 -> 문자열 4개를 담을 수 있는 배열을 만들겠다.
		String[] coffees = new String[4];
		coffees[0] = "아메리카노";
		coffees[1] = "카페모카";
		coffees[2] = "라떼";
		coffees[3] = "카푸치노";
		
		// 위의 배열 선언과 값의 할당을 별개로 했는데, 한 번에 선언과 할당이 가능하다.
		String[] coffees2 = {"아메리카노", "카페모카", "라떼", "카푸치노"};
		
		System.out.println(coffees[0] + " 하나");
		System.out.println(coffees[1] + " 하나");
		coffees[2] = "에스프레소"; // 중간에 값 바꾸기도 가능
		System.out.println(coffees[2] + " 하나");
		System.out.println(coffees[3] + " 하나");
		System.out.println("주세요.");
	}
}
