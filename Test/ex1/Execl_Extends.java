package Test.ex1;

class School {
	// 부모 클래스
	// 메소드 오버로딩
	public int calc(int a, int b) {
		return a+b;
	}
	public double calc(double a, double b) {
		return a*b;
	}
}

class Sungil extends School {
	// 자식 클래스
	// private는 클래스 내에서 접근, public 어디서든 접근 (접근제어자)
	// private로 x 변수를 선언하였기 떄문에 외부에서 사용할 수 없고, 메소드 proc를 통해서만 사용 가능하다 -> 캡슐화
	private int x;
	public int proc(int a, int b, int c) {
		if (a==1) {
			return calc(b, c);
		} else {
			x = a;
			return x;
		}
	}
	// 생성자
	Sungil() {
		System.out.print("성일정보고등학교 ");
		x=0;
	}
}

public class Execl_Extends {
	public static void main(String[] args) {
		
		Sungil sw = new Sungil(); // "성일정보고등학교" 라고 출력
		System.out.println("소프트웨어개발과"); // "성일정보고등학교 소프트웨어개발과" 라고 출력됨
		System.out.println("Result : " + sw.proc(1, 100, 200)); // 위에 문장 다음 줄에 "Result : 300"
		System.out.println("Result : " + sw.calc(3.0, 4.0)); 	// 위에 문자 다음줄에 "Result : 12.0"
		
		// 결과
		// 성일정보고등학교
		// 소프트웨어개발과
		// Result : 300
		// Result : 12.0
	}
}
