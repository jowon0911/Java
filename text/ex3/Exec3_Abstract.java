package text.ex3;

// 추상 메서드를 포함하는 클래스는 꼭 abstract을 class 앞에 붙여서 추상 클래스임을 나타내야 함.
abstract class Animal {
	String name;

	Animal(String name) {
		this.name = name;
	}
	void eat() {
		System.out.println(name + "가 먹이를 먹습니다.");
	}
	// abstract 가 붙은 메서드는 추상 메서드로 기능을 구현하지 않는다.
	// 해당 메서드는 자식이 코드를 구현해서 사용해야 한다. 즉 오버라이딩을 꼭 해야한다.
	abstract void sound();
}

class Dog extends Animal {
	Dog(String name) {
		super(name); // 부모의 생성자 나의 파라미터 값인 name을 전달
	}
	
	@Override
	void sound() {
		System.out.println(name + "가 멍멍 짖습니다.");
	}
}

class Cat extends Animal {
	Cat(String name) {
		super(name);
	}
	@Override
	void sound() {
		System.out.println(name + "가 야옹 소리를 냅니다.");
	}
}

public class Exec3_Abstract {
	public static void main(String[] args) {
		// 다형성
		Animal dog = new Dog("바둑이");
		Animal cat = new Cat("나비");
		
		dog.eat();
		dog.sound();
		cat.eat();
		cat.sound();
	}
}
