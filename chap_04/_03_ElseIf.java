package chap_04;

public class _03_ElseIf {
	public static void main(String[] args) {
		// 한라봉 에이드가 있으면 +1
		// 또는 망고 주스가 있으면 +1
		// 또는 아이스 아메리카노 +1
		
		boolean hallabongAde = true;
		boolean mangoJuice = true;
		
		if (hallabongAde) {
			System.out.println("한라봉 에이드 한 잔 주세요.");
		} else if (mangoJuice) {
			System.out.println("없으면 망고주스 한 잔 주세요.");
		} else {
			System.out.println("둘 다 없으면 아이스 아메리카노 한 잔 주세요.");
		}
		
		System.out.println("커피 주문 완료 #1");
		
		hallabongAde = false;
		mangoJuice = false;
		boolean orangeJuice = true;
		if (hallabongAde) {
			System.out.println("한라봉 에이드 한 잔 주세요.");
		} else if (mangoJuice) {
			System.out.println("없으면 망고주스 한 잔 주세요.");
		} else if (orangeJuice) {
			System.out.println("둘 다 없으면 아이스 오랜지 주스 한 잔 주세요.");
		} else {
			System.out.println("셋 다 없으면 아이스 아메리카노 한 잔 주세요.");
		}
		System.out.println("커피 주문 완료 #2");
		
		hallabongAde = false;
		mangoJuice = false;
		orangeJuice = false;
		
		// else 없어도 가능
		if (hallabongAde) {
			System.out.println("한라봉 에이드 한 잔 주세요.");
		} else if (mangoJuice) {
			System.out.println("없으면 망고주스 한 잔 주세요.");
		} else if (orangeJuice) {
			System.out.println("둘 다 없으면 아이스 오랜지 주스 한 잔 주세요.");
		}
		
		System.out.println("커피 주문 완료 #3");
	}
}
