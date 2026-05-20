package chap_04;

public class _11_Quiz {
	public static void main(String[] args) {
		// 1부터 100까지 숫자 중 3의 배수만 출력하기
		// ㅈ간 continue 사용
		
		for (int i=0; i<=100; i++) {
			if( i%3 !=0) {
				continue;
			}
			System.out.println(i);
		}
		
		System.out.println("-----------------------");
		
		// 문제 2
		// 4의 배수이지만 8의 배수는 제외하고 출력
		
		for (int i = 1; i <= 100; i++) {
		    if (i % 4 == 0) {
		    	if(i % 8 == 0) {
		    		continue;
		    	}
		    }
		    System.out.println(i);
		}
		System.out.println("------------------------");
		
		// 문제3
		// 1부터 100까지의 숫자 중 7과 9의 최소공배수를 찾으시오.
		
		for(int i=0; i<=100; i++) {
			if (i % 7 == 0 || i % 9 == 0) {
				System.out.println(i);
				break;
			}
		}
	}
}
