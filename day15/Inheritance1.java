package day15;

class Dad {
    int money = 2000;

    void showMoney() {
        System.out.println("Dad Money: " + money);
    }
}

class Son extends Dad {

    void buyThings() {
        System.out.println("Son is buying things");
    }
}
public class Inheritance1{
public static void main(String[] args) {
    Son s = new Son();

    s.showMoney();
    s.buyThings();
}
}