package chap_03;

public class _04_EscapeSequence {

	public static void main(String[] args) {
		System.out.println("자바가");
		System.out.println("너무");
		System.out.println("어려워요!");
		
		// 줄바꿈 : \n
		System.out.println("자바가\n너무\n어려워요!");
		
		// 탭 : \t (정렬용, 공백)
		System.out.println("해물파전\t\t9000원");
		System.out.println("김치전\t\t8000원");
		System.out.println("부추전\t\t8000원");
		
		// 역슬래시 출력 " \\
		System.out.println("C:\\Program Files\\Java");
		
		// 큰따옴표 출력 : \"
		System.out.println("모카와 라떼가 \"냐용\"이라고 울었어요!");
		
		// 작은 따옴표 출력 : \'
		System.out.println("라떼가 '뭘 봐?' 라는 표정을 지었어요!!");
		System.out.println("라떼가 \'뭘 봐?\' 라는 표정을 지었어요!!");
		
		char c = 'A';
		System.out.println(c);
		c = '\'';
		System.out.println(c);
		
	}

}
