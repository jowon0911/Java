package chap07;

public class _05_MethodOverloading {
	// 메소드 오버로딩이란
	// 멧드 이름은 같지만 매개변수의 수나 타입이 다른 여러 메소드를 정의할 수 있는 기능
	// 호출 시 전달된 인자(피라미터)에 따라 적절한 메소드가 자동 선택됨
	public static void main(String[] args) {
		BlackBox b1 = new BlackBox();
		b1.modelName = "하양이";
		
		b1.record(true, true, 10); // 사용자 지정 모드
		System.out.println("------------------");
		b1.record();
		System.out.println("------------------");
		b1.record(true, 15);
	}
}
