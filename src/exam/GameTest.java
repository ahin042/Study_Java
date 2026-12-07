package exam;

public class GameTest {
    public static void main(String[] args) {
        GameTest game = new GameTest();

        Unit[] units = new Unit[3];

        units[0] = new Warrior();
        units[1] = new Archer();
        units[2] = new Healer();

        for (Unit u : units) {
            u.attack();
            game.useSkill(u);
        }

    }

    public void useSkill(Unit unit) {
        if (unit instanceof Warrior) {
            ((Warrior) unit).guard();
        } else if (unit instanceof Archer) {
            ((Archer) unit).hide();
        } else if (unit instanceof Healer) {
            ((Healer) unit).heal();
        } else {
            System.out.println("스킬이 없는 유닛입니다.");
        }
    }
}

class Unit {
    public void attack() {
        System.out.println("유닛이 공격합니다.");
    }
}

class Warrior extends Unit {
    public void attack() {
        System.out.println("전사가 칼로 벱니다.");
    }
    public void guard() {
        System.out.println("전사가 방패로 막습니다.");
    }
}

class Archer extends Unit {
    public void attack() {
        System.out.println("궁수가 활을 쏩니다.");
    }
    public void hide() {
        System.out.println("궁수가 숨습니다.");
    }
}

class Healer extends Unit {
    public void attack() {
        System.out.println("힐러가 지팡이로 때립니다.");
    }
    public void heal() {
        System.out.println("힐러가 체력을 회복시킵니다.");
    }
}
