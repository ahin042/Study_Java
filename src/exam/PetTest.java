package exam;
import java.util.ArrayList;

public class PetTest {
    public static void main(String[] args) {
        ArrayList<Pet> petList = new ArrayList<Pet>();

        petList.add(new Dog());
        petList.add(new Cat());
        petList.add(new Bird());

        for (Pet pet : petList) {
            pet.sound();
        }

        System.out.println("====다운 캐스팅====");

        for (Pet pet : petList) {
            if (pet instanceof Dog) {
                Dog d = (Dog) pet;
                d.fetch();
            } else if (pet instanceof Cat) {
                Cat c = (Cat) pet;
                c.climb();
            } else if (pet instanceof Bird) {
                Bird b = (Bird) pet;
                b.fly();
            } else {
                System.out.println("지원되지 않는 동물입니다.");
            }
        }
    }
}


class Pet {
    public void sound() {
        System.out.println("동물이 소리를 냅니다.");
    }
}

class Dog extends Pet {
    public void sound() {
        System.out.println("강아지가 멍멍 짖습니다.");
    }
    public void fetch() {
        System.out.println("강아지가 공을 물어옵니다.");
    }
}

class Cat extends Pet {
    public void sound() {
        System.out.println("고양이가 야옹 웁니다.");
    }
    public void climb() {
        System.out.println("고양이가 나무에 오릅니다.");
    }
}

class Bird extends Pet {
    public void sound() {
        System.out.println("새가 짹짹 지저귑니다.");
    }
    public void fly() {
        System.out.println("새가 하늘을 납니다.");
    }
}