package ex2;

class Animal {
	int a = 10;
	public Animal() {
		System.out.println("동물의 소리");
	}
	void sound() {
		System.out.println("동물이 소리를 냅니다. a=" + a);
	}
}

class Cat extends Animal {
	// Animal 자식 클래스
	int b = 20;
	
	@Override
	void sound() {
		System.out.println("고양이가 야용 합니다. b=" + b + "a=" + a);
	}
}

class Dog extends Cat {
	// Animal 자손 클래스이자 Cat 자식 클래스
	int c = 30;
	
	@Override
	void sound() {
		System.out.println("강아지가 멍멍 합니다. c=" + c + "b=" + b + "a=" + a);
	}
}

public class Exec2_Overriding {
	public static void main(String[] args) {
		Cat cat = new Cat();
		Dog dog = new Dog();
		
		dog.sound();
		
//		출력
//		동물의 소리
//		동물의 소리
//		강아지가 멍멍 합니다. c=30 b=20 a=10
	}
}
