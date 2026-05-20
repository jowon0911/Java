package d;

import java.util.*;

public class quiz1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String id = sc.nextLine();
		
		System.out.println(id.substring(0,8));
		
		System.out.println(id.substring(0, id.indexOf("-") + 2));
	}
}
