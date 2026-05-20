package chap07;

public class _02_InstanceVariables {
	/* 인스턴스 변수란
	   클래스 내부에서 선언된 변수로, 객체가 생성될 때 마다 독립적으로 존재하는 변수
	   객체마다 서로 다른 값을 가질 수 있다.
	   클래스의 설계도에서는 하나지만, 인스턴스마다 복제되어 존재
	*/
	public static void main(String[] args) {
		BlackBox b1 = new BlackBox();
		// BlackBox 클래스에 존재하는 4개의 필드를 b1 인스턴스의 인스턴스 변수로 넘어온다.
		b1.modelName = "까망이";
		b1.resolution = "FHD";
		b1.price = 200000;
		b1.color = "BLACK";
		
		System.out.println(b1.modelName);
		System.out.println(b1.resolution);
		System.out.println(b1.price);
		System.out.println(b1.color);
		
		BlackBox b2 = new BlackBox();
		b2.modelName = "하양이";
		b2.resolution = "UHD";
		b2.price = 300000;
		b2.color = "WHITE";
		
		System.out.println(b2.modelName);
		System.out.println(b2.resolution);
		System.out.println(b2.price);
		System.out.println(b2.color);
	}
}
