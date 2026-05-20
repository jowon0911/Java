package chap06;

public class _01_Method {
	
	public static void sayHello() {
		System.out.println("안녕하세요? 메소드입니다.");
	}
	
	public static void main(String[] args) {
		// 메소드란
		// 특정한 동작(코드)을 한 번만 정의하고,
		// 필요할 때마다 호출해서 사용할 수 있는 코드 블록이다.
		System.out.println("메소드 호출 전");
		sayHello();
		sayHello();
		sayHello();
		System.out.println("메소드 호출 후");
	}
}
