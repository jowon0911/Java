package chap07;

import chap07.Camera.Camera;
import chap07.Camera.FactoryCam;
import chap07.Camera.SpeedCam;

public class _11_Inheritance {
	// 상속이란?
	// 기존 클래스(부모 클래스)의 속성(필드)과 기능(메소드)을 새로운 클래스(자식 클래스)가 물려받는 것
	// extends 키워드를 통해 부모 클래스의 속성과 기능을 자식 클래스에 상속을 받을 수 있다.
	
	// 장점
	// 1. 중복 코드 제거
	// 2. 유지 보수 용이
	// 3. 확정성 높은 코드 작성 기능
	public static void main(String[] args) {
		// 객체 생성
		Camera camera = new Camera();
		FactoryCam factoryCam = new FactoryCam();
		SpeedCam speedCam = new SpeedCam();
		
		System.out.println(camera.name);
		System.out.println(factoryCam.name);
		System.out.println(speedCam.name);
		
		// 메소드 호출
		camera.takePiture();
		factoryCam.recordVideo();
		speedCam.takePiture();
		
		factoryCam.detectFire();
		speedCam.checkSpeed();
		speedCam.recongnizeeLicensePlate();
	}
}
