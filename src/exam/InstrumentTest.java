package exam;

import java.util.ArrayList;

public class InstrumentTest {
    public static void main(String[] args) {
        ArrayList<Instrument> list = new ArrayList<Instrument>();
        list.add(new Piano());
        list.add(new Guitar());
        list.add(new Drum());
        list.add(new Piano());

        for (int i = 0; i < list.size(); i++) {
            Instrument ins = list.get(i);      // 한 번만 꺼내서 변수에 담기
            ins.play();                        // 다운캐스팅 없이 호출 (다형성)
            if (ins instanceof Piano) {
                Piano piano = (Piano) ins;     // 다운캐스팅
                piano.pressPedal();
            } else if (ins instanceof Guitar) {
                Guitar guitar = (Guitar) ins;
                guitar.tune();
            } else if (ins instanceof Drum) {
                Drum drum = (Drum) ins;
                drum.rollStick();
            } else {
                System.out.println("알 수 없는 악기입니다.");
            }
        }
        System.out.println("연주 끝!");
    }
}

class Instrument {
    public void play() {
        System.out.println("악기를 연주합니다.");
    }
}

class Piano extends Instrument {
    @Override
    public void play() {
        System.out.println("피아노를 칩니다.");
    }

    public void pressPedal() {
        System.out.println("페달을 밟습니다.");
    }
}

class Guitar extends Instrument {
    @Override
    public void play() {
        System.out.println("기타를 칩니다.");
    }

    public void tune() {
        System.out.println("기타 줄을 조율합니다.");
    }
}

class Drum extends Instrument {
    @Override
    public void play() {
        System.out.println("드럼을 두드립니다.");
    }

    public void rollStick() {
        System.out.println("스틱을 돌립니다.");
    }
}