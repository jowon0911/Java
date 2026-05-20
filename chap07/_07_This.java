package chap07;

public class _07_This {
	// 클래스 내부에서 인스턴스 변수와 메소드 간의 충동 -> 해결하는 방법
	// this 란?
	// 현재 클래스에서 생성된 객체 자신을 참조하는 키워드
	// 주로 인스턴스 변수와 지역 변수의 이름이 같을 때 구분하기 위해
	// 메소드 내부에서 자기 자신의 필드 또는 메스도를 지칭할 때 사용
	public static void main(String[] args) {
		BlackBox b1 = new BlackBox();
		b1.modelName = "까망이";
		b1.appendModelName("(최신형)");
		System.out.println(b1.modelName);
	}
}
