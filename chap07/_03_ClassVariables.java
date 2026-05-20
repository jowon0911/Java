package chap07;

public class _03_ClassVariables {
	/* 클래스 변수란?
	   클래스의 공통으로 속한 변수
	   static 키워드를 사용하며, 모든 객체가 공유
	   객체를 만들지 않아도 클래스명.변수 로 접근 가능
	   객체마다 따로 존재하지 않음 -> 한 번 바꾸면 전부 바뀜
	*/
	public static void main(String[] args) {
		BlackBox b1 = new BlackBox();
		b1.modelName = "까망이";
		System.out.println(b1.modelName);
		System.out.println(b1.brandName);
		
		BlackBox b2 = new BlackBox();
		b2.modelName = "하양이";
		System.out.println(b2.modelName);
		System.out.println(b2.brandName);
		
		// 클래스 변수 확인 (기능 개발 전)
		System.out.println(" - 개발 전 -");
		System.out.println(b1.modelName + "자동 신고 기능: " + b1.canAutoReport);
		System.out.println(b2.modelName + "자동 신고 기능: " + b2.canAutoReport);
		System.out.println("모든 블랙박스 제품 자동 시고 기능: " + BlackBox.canAutoReport);
		
		// 클래스 변수 변경 (기능 개발 후)
		BlackBox.canAutoReport = true;
		System.out.println(b1.modelName + "자동 신고 기능: " + b1.canAutoReport);
		System.out.println(b2.modelName + "자동 신고 기능: " + b2.canAutoReport);
		System.out.println("모든 블랙박스 제품 자동 시고 기능: " + BlackBox.canAutoReport); // 권장 방식
	}
}
