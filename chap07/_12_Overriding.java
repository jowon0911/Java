package chap07;

import chap07.Camera.Camera;
import chap07.Camera.FactoryCam;
import chap07.Camera.SpeedCam;

public class _12_Overriding {
	// 메소드 오버라이딩이란?
	// 부모 클래스의 메소드를 자식 클래스에서 동일한 이름과 형태로 다시 정의하는 것
	// 부모 클래스의 기본 기능을 자식 클래스에서 상황에 맞게 벼경하고 싶을 때 사용함.
	
	public static void main(String[] args) {
		Camera camera = new Camera();
		FactoryCam factoryCam = new FactoryCam();
		SpeedCam speedCam = new SpeedCam();
		
		camera.showMainFeature();
		factoryCam.showMainFeature();
		speedCam.showMainFeature();
	}
}
