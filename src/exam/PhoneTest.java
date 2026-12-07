package exam;

public class PhoneTest {
    public static void main(String[] args) {
        Phone p = new SmartPhone();
        p.call();

        if (p instanceof SmartPhone) {
            SmartPhone s = (SmartPhone)p;
            s.playGame();
        }

    }
}

class Phone {
    public void call() {
        System.out.println("전화를 겁니다.");
    }
}

class SmartPhone extends Phone {
    public void call() {
        System.out.println("스마트폰으로 전화를 겁니다.");
    }
    public void playGame() {
        System.out.println("스마트폰으로 게임을 합니다.");
    }
}
