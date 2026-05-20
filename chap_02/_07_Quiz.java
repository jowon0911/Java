package chap_02;

import java.util.*;

public class _07_Quiz {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수를 입력하세요: ");
		int num = sc.nextInt();
		
		String result = (num > 0) ? "양수입니다." : (num < 0) ? "음수입니다." : "0입니다.";
		System.out.println(num + " -> " + result);
	}
}

/*
 * 사용자로부터 정수를 하나 입력 받아, 그 수가 양수인지, 음수인지, 혹은 0인지 판별하여 
 * 출력하는 프로그램을 작성하시오. 꼭 삼항연산자
 * 식만 사용하여 결과를 도축해야 한다.
 */