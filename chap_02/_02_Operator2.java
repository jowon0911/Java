package chap_02;

public class _02_Operator2 {
	public static void main(String[] args) {
		// 대입 연산자
		int num = 10;
		// 여기서 이퀄기호(=)는 같다는 의미가 아니라 오른쪽의 값을 왼쪽에 대입한다는 뜻이다.
		num = num + 2;
		// num의 현재 값인 10에다가 2를 더한 후에 다시 num 변수에 결과(10+2)를 대입한다는 뜻이다
		System.out.println("num: " + num);
		
		num = num - 2;
		System.out.println("num: " + num);
		
		num = num * 2;
		System.out.println("num: " + num);
		
		num = num / 2;
		System.out.println("num: " + num);
		
		num = num % 2;
		System.out.println("num: " + num);
		// 대입연산자(=)은 항상 가장 마지막에 실행되는 최후순위의 연산 순서를 가진다.
		
		System.out.println("--------- 구분선 ---------");
		// 복합 대입연산자
		num = 10;
		System.out.println(num);
		num += 2; // num = num + 2; 와 같은 계산식이다.
		System.out.println("복합연산자 num: " + num);
		
		num -= 2;
		System.out.println("복합연산자 num: " + num);
		
		num *= 2;
		System.out.println("복합연산자 num: " + num);
		
		num /= 2;
		System.out.println("복합연산자 num: " + num);
		
		num %= 2;
		System.out.println("복합연산자 num: " + num);
		
	}
}
