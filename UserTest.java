package day9classwork;

public class UserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AdminUser ad = new AdminUser();
		ad.displayUserTYpe();
		ad.showMessage();
		
		
		GuestUser g = new GuestUser();
		g.displayUserTYpe();
		g.showMessage();
	}

}
