package chap07;

public class BlackBox {
	// 필드(라고 함) 또는 인스턴스
	
	String modelName;
	String resolution;
	int price;
	String color;
	String seriaNumber;

	//클래스 변수
	static boolean canAutoReport = false;
	
	// 파라미터가 존재하지 않는 생성자를 기본생성자라고 한다.
	// 개발자가 직접 코드를 작성하지 않을 경우 자바가 컴파일 단계에서 자동으로 기본생성자를 만들어준다.
	BlackBox() {
		System.out.println("기본 생성자 호출");
		this.seriaNumber = "0001";
	}
	
	// 매개변수(파라미터)가 포함된 생성자
	BlackBox(String modelName, String resolution, String color) {
		System.out.println("사용자 정의 생성자 호출");
		this.modelName = modelName;
		this.resolution = resolution;
		this.price = price;
		this.color = color;
		this.seriaNumber = seriaNumber;
	}
	
	BlackBox(String modelName, String resolution, int price, String color) {
		System.out.println("사용자 정의 생성자 호출");
		this.modelName = modelName;
		this.resolution = resolution;
		this.price = price;
		this.color = color;
		this.seriaNumber = "0001";
	}
	
	// Getter
	public String getModelName() {
		return modelName;
	}
	
	public String getResolution() {
		if (resolution == null || resolution.isEmpty()) {
			return "판매자에게 문의하세요.";
		}
		return resolution;
	}
	
	public int getPrice() {
		return price;
	}
	
	public String getColor() {
		return color;
	}
	
	
	// Setter
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	
	public void setResolution(String resolution) {
		this.resolution = resolution;
	}
	
	public void setPrice(int price) {
		if (price < 0) {
			this.price = 20000000;
		} else {
			this.price = price;
		}
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	// 메서드
	void autoReport() {
		if (canAutoReport) {
			System.out.println("충돌이 감지되어 자동으로 신고합니다");
		} else {
			System.out.println("자동 신고 기능이 지원되지 않습니다. 업데이트를 확인하세요.");
		}
	}

	void insertMemoryCard(int capacity) {
		System.out.println("메모리 카드가 삽입되었습니다 용량: " + capacity + "GB");
	}

	void formatMemoryCard() {
		System.out.println("메모리 카드가 포멧되었습니다");
	}

	int getVideoFileCount(int type) {
		if (type == 1) {
			return 9;
		} else if (type == 2) {
			return 1;
		} else {
			System.out.println("잘못된 요청");
			return 0;

		}

	}

	void record() {
		record(true, true, 3);

	}

	void record(int min) {
		record (true, true, min);
	}

	void record(boolean showDateTime, int min) {
		record(true, false, min);
	}
	
//	void record(boolean showSpeed, int min) {
//		record(false, true, min);
//	}
//	showDateTime과 showSpeed 타입에 매게변수 이름은 달라도, 타입니 동일하고 매게변수의 숫자가 동일하므로 오버로딩을 할 수 없다.
	void record(boolean showDateTime, boolean showSpeed, int min) {
		System.out.println("녹화를 시작합니다.");
		if (showDateTime) {
			System.out.println("- 날짜 정보가 표시됩니다.");
		}
		
		if (showSpeed) {
			System.out.println("- 속도 정보가 표시됩니다.");
		}
		System.out.println("- 영상은 " + min + "분 단위로 저장됩니다.");
	}
							  // 파라미터
	void appendModelName(String modelName) {
		this.modelName = this.modelName + modelName;
		// this는 this가 쓰여저 있는 클래스의 가르킨다.
	}
	
	// 서비스센터 안내하는 클래스 매소드 생성 static은 메모리에 올려라
	static void callServiceCenter() {
		System.out.println("서비스 센터(1588-0000)로 연결합니다.");
	}
	
}