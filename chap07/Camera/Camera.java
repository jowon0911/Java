package chap07.Camera;

public class Camera {
	public String name;
	
	public Camera() {
		this.name = "일반 카메라";
	}
	
	public void showMainFeature() {
		System.out.println(this.name + "의 주요 기능 : 사진 촬영");
	}
	
	public void takePiture() {
		System.out.println("사진을 촬영합니다.");
	}
	
	public void recordVideo() {
		System.out.println("동영상을 녹화합니다.");
	}
}
