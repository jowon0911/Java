package chap06;

public class _03_Return {
	// return 이란
	// 메소드 실행 결과를 "밖으로 돌려주는 값"
	// void가 아닌 경우, 반드시 return을 사용해야 함.
	
	// 호텔 전화번호를 반환하는 메소드
	// String 타입의 반환 값이 필요하다
	public static String getPhoneNumber() {
		String phoneNumber = "02-1234-5678";
		return phoneNumber;
	}
	
	public static String getAddress() {
		return "서울시 영등포구";
	}
	
	public static String getActivities() {
		return "볼링장, 탁구장, 노래방";
	}
	
	// void -> 반환값이 없다
	public static void main(String[] args) {
		String contactNumber = getPhoneNumber();
		System.out.println("호텔 전화번호: " + contactNumber);
		
		String address = getAddress();
		System.out.println("호텔 주소: " + address);
		
		System.out.println("호텔 액티비티: " + getActivities());
	}
}
