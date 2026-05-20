package exam;
// 흐름을 예측하기 어렵게 만드는 구조
// first, second : label 이라고 함.
// label을 남용하여 여기저기서 흐름을 끊고 튀어나가게 설계하면, 자료에서 경고하는 가독성 저하가 발생한다.
public class BadLabel {

	public static void main(String[] args) {
		first: {
			second: {
				System.out.println("여기는 두 번째 블록");
				if(true) break first;  // first(첫 번째) 블록을 나가라
				System.out.println("이 코도는 절대 실행되지 않아");
			}
			System.out.println("이 코드도 실행되지 않음");
		}
		System.out.println("결국 여기로 바로 이동함.");
	}

}
