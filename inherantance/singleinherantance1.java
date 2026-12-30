package inherantance;
class parent{
	int money=2000;
	void showMoney() {
		System.out.println("Parent has Rs: "+money);
	}
}
class child extends parent{
	void useMoney() {
		System.out.println("child is using the money");
	}
}
public class singleinherantance1 {

	public static void main(String[] args) {
		child c=new child();
		c.showMoney();
		c.useMoney();

	}

}
