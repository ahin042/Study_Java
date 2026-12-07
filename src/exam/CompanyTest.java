package exam;

public class CompanyTest {
    public static void main(String[] args) {
        Employee[] list = new Employee[4];
        list[0] = new Developer("김개발");
        list[1] = new Designer("박디자");
        list[2] = new Employee("최신입");
        list[3] = new Manager("이관리");

        for (int i = 0; i < list.length; i++) {
            list[i].work();
            doSpecialWork(list[i]);
        }
    }

    static void doSpecialWork(Employee emp) {
        if (emp instanceof Developer) {
            Developer dev = (Developer) emp;
            dev.fixBug();
        } else if (emp instanceof Designer) {
            Designer des = (Designer) emp;
            des.drawIcon();
        } else if (emp instanceof Manager) {
            Manager man = (Manager) emp;
            man.holdMeeting();
        } else {
            System.out.println(emp.name + "님은 특별 업무가 없습니다.");
        }
    }
}

class Employee {
    protected String name;
    public Employee(String name) {
        this.name = name;
    }

    public void work() {
        System.out.println(name + "님이 일을 합니다.");
    }
}

class Developer extends Employee {
    public Developer(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println(name + "님이 코드를 작성합니다.");
    }

    public void fixBug() {
        System.out.println(name + "님이 버그를 고칩니다.");
    }
}

class Designer extends Employee {
    public Designer(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println(name + "님이 화면을 디자인합니다.");
    }

    public void drawIcon() {
        System.out.println(name + "님이 아이콘을 그립니다.");
    }
}

class Manager extends Employee {
    public Manager(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println(name + "님이 일정을 관리합니다.");
    }

    public void holdMeeting() {
        System.out.println(name + "님이 회의를 엽니다.");
    }
}