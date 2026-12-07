package exam;

import java.util.ArrayList;

public class CustomerTest {
    public static void main(String[] args) {
        ArrayList<Customer> customerList = new ArrayList<Customer>();

        customerList.add(new Customer("이순신"));
        customerList.add(new VIPCustomer("김홍도", 1002));
        customerList.add(new GoldCustomer("장보고"));
        customerList.add(new VIPCustomer("신사임당", 1003));

        for (Customer c : customerList) {
            int price = 10000;
            int discountedPrice = c.calcPrice(price);
            System.out.println(c.customerName + "님의 등급은 " + c.customerGrade + "이며, 지불할 금액은 " + discountedPrice + "원입니다.");
            if (c instanceof VIPCustomer) {
                VIPCustomer vip = (VIPCustomer) c;
                System.out.println("담당 상담원 아이디는 " + vip.getAgentID() + "입니다.");
            }
        }
    }
}

class Customer {
    protected String customerName;
    protected String customerGrade;

    public Customer(String customerName) {
        this.customerName = customerName;
        this.customerGrade = "SILVER";
    }

    public int calcPrice(int price) {
        return price;
    }
}

class VIPCustomer extends Customer {
    private int agentID;

    public VIPCustomer(String customerName, int agentID) {
        super(customerName);
        this.customerGrade = "VIP";
        this.agentID = agentID;
    }

    public int calcPrice(int price) {
        return price - (int)(price * 0.1);
    }

    public int getAgentID() {
        return agentID;
    }
}

class GoldCustomer extends Customer {
    public GoldCustomer(String customerName) {
        super(customerName);
        this.customerGrade = "GOLD";
    }

    public int calcPrice(int price) {
        return price - (int)(price * 0.05);
    }
}
