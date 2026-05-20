package chap07;

public class _09_GetterSetter {
	// Getter & Setter
	// 클래스 외부에서 객체의 데이터를 안전하게 접근/설정하기 위한 메소드
	
	// 목적
	// 1. 외부에서 직접 변수 값을 변경하지 못하도록 막는다.
	// 2. 유효성 검사나 기록 로그 등의 처리를 추가할 수 있다.
	public static void main(String[] args) {
		BlackBox b1 = new BlackBox();
		b1.modelName = "까망이";
		b1.price = 200000;
		b1.color = "블랙";
		
		// 직접 변수를 변경 (문제 발생 가능)
		b1.price = -5000;
		System.out.println("가격: " + b1.price + "원");
		
		// 값이 없는 변수 접근
		System.out.println("해상도: " + b1.resolution);
		
	}
}
