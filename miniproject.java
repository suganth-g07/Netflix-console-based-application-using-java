package miniproject;
import java.util.Scanner;
public class miniproject {
	public static void greet() {
		Scanner s = new Scanner(System.in);
		System.out.println("			📺🍿 Welcome to Netflix! 🎥🎬");
		
	}
	public static void watchmenu() {
		Scanner s = new Scanner(System.in);
		String movies[] = {"1.F1","2.Fight club","3.Spider-man","4.Insidious","5.Fast & Furious"};
		String series[] = {"1.Breaking bad","2.Stranger things","3.Dark","4.Money heist","5.Peaky blinders"};
		System.out.print("1.🎬Movies/2.📺Tv series/3.Logout: ");
		String choice = s.nextLine();
			if(choice.equals("1") || choice.equalsIgnoreCase("Movies")) {
				for(int i=0; i<movies.length; i++) {
					System.out.println(movies[i]);
				}
				System.out.print("🍿Enter your choice: ");
				int choice1 = s.nextInt();
				System.out.println("			"+movies[choice1-1]+" 🎥Now playing.....");
				exit();
			}
			else if(choice.equals("2") || choice.equalsIgnoreCase("Tv series") || choice.equalsIgnoreCase("series")) {
				for(int i=0; i<series.length; i++) {
					System.out.println(series[i]);
				}
				System.out.print("🍿Enter your choice: ");
				int choice2 = s.nextInt();
				System.out.println("			"+series[choice2-1]+" 🎥Now playing.....");
				exit();
			}
			else if(choice.equals("3") || choice.equalsIgnoreCase("logout")) {
				System.out.println("Logged out!");
				System.exit(0);
			}
			else {
				System.err.println("❌Enter valid option!");
			}
	}
	public static void exit() {
		Scanner s = new Scanner(System.in);
		System.out.println("do you wish to exit?:");
		String exit1 = s.next();
		if(exit1.equals("1") || exit1.equalsIgnoreCase("yes") || exit1.equalsIgnoreCase("exit")) {
			System.out.println("Exited successfully!");
			watchmenu();
		}
	}
	public static void login() {
		Scanner s = new Scanner(System.in);
		System.out.print("➜]1.Login/2.Create new account/3.exit: ");
		String usem[] = {"suganth28@gmail.com",
						"john12@gmail.com",
						"mike23@gmail.com",
						"peter456@gmail.com",
						"adam34@gmail.com"};
		String usphn[] = {""};
		String email1 = "suganth28@gmail.com";
		String mobnum = "7339636995";
		String password1 = "Suganth123";
		
//			
		String a = s.nextLine();
		if(a.equals("1") || a.equalsIgnoreCase("login")) {
			System.out.print("Enter your ✉Email: ");
			String em = s.next();
			System.out.print("Enter your password: ");
			String pw = s.next();	
				if(em.equals(email1) && pw.equals(password1)) {
					System.out.println("Logged in successfully!➜]");
					System.out.println("			📺🍿 Netflix and Chill! 🎥🎬");
					watchmenu();
				}
				else {
					System.err.println("❌Invalid credentials");
					System.out.println("1.Try again/2.Exit: ");
					String choice5 = s.nextLine();
					if(choice5.equals(1) || choice5.equalsIgnoreCase("try again")) {
						login();
					}
					else if(choice5.equals(2) || choice5.equalsIgnoreCase("exit")) {
						System.exit(0);
					}
				}
		}
		else if(a.equals("2") || a.equalsIgnoreCase("Create new account")) {
			create();
		}
		else if(a.equals("3") || a.equalsIgnoreCase("exit")) {
			System.exit(0);
		}
		else {
			System.err.println("❌Enter a valid option!");
		}
	}
	
	public static void create() {
		Scanner s = new Scanner(System.in);
		String upi = "suganth28@okicici";
		String upin = "281004";
		int accbl = 500;
		String debit = "987654321";
		String dpin = "2810";
		System.out.print("Enter your ✉︎Email: ");
		String em1 = s.next();
		System.out.print("Enter a new Password: ");
		String pw1 = s.next();
		System.out.println("Which plan do you wish to subscribe🍿🎬: ");
		String plans[] = {"1.Mobile 480p - Monthly Price💳: 149₹",
						"2.Basic 720p - Monthly Price💳: 199₹",
						"3.Standard 1080p - Monthly Price💳: 499₹",
						"4.Premium 4K+HDR - Monthly Price💳: 649₹",
						"5.Exit"};
		int mobile = 149;
		int basic = 199;
		int standard = 499;
		int premium = 649;
		for(int i=0; i<plans.length; i++) {
			System.out.println(plans[i]);
		}
		System.out.print("🛒Enter your choice: ");
		int choice = s.nextInt();
		switch(choice) {
			case 1:
				System.out.println(plans[0]);
				System.out.print("Enter your payment mode: 1.upi/2.debit: ");
				String pchoice = s.next();
				
				if(pchoice.equals("1")) {
					System.out.print("Enter your upi id: ");
					String upiidin = s.next();
						if(upiidin.equals(upi)) {
							System.out.print("Enter your upi pin: ");
							String upinin = s.next();
							if(upinin.equals(upin)) {
								if(mobile<=accbl) {
									System.out.println("Payment successfull, account created✅!");
									System.out.println("You will now be redirected to login page🔄!......");
									login();
								}
								else {
									System.err.println("Insufficient bank balance!");
								}
							}
							else {
								System.err.println("❌Incorrect upi pin!");
								System.out.println("Try again/Exit: ");
								int choice7 = s.nextInt();
								if(choice7==1) {
									login();
								}
								else if(choice7==2) {
									System.exit(0);
								}
							}
						}
				}
				else {
					System.err.println("❌Incorrect upi id!");
					System.out.println("Try again/Exit: ");
					int choice6 = s.nextInt();
					if(choice6==1) {
						login();
					}
					else if(choice6==2) {
						System.exit(0);
					}
				}
				break;
			case 2:
				System.out.println(plans[1]);
				System.out.print("Enter your payment mode: upi📱/debit💳: ");
				String pchoice1 = s.next();
				
				if(pchoice1.equals("1")) {
					System.out.print("Enter your upi id: ");
					String upiidin = s.next();
						if(upiidin.equals(upi)) {
							System.out.print("Enter your upi pin: ");
							String upinin = s.next();
							if(upinin.equals(upin)) {
								if(basic<=accbl) {
									System.out.println("Payment successfull, account created✅!");
									System.out.println("You will now be redirected to login page🔄!......");
									login();
								}
								else {
									System.err.println("Insufficient bank balance!");
									System.out.println("Try again/Exit: ");
									int choice5 = s.nextInt();
									if(choice5==1) {
										login();
									}
									else if(choice5==2) {
										System.exit(0);
									}
								}
							}
							else {
								System.err.println("❌Incorrect upi pin!");
								System.out.println("Try again/Exit: ");
								int choice5 = s.nextInt();
								if(choice5==1) {
									login();
								}
								else if(choice5==2) {
									System.exit(0);
								}
							}
						}
				}
				else {
					System.err.println("Incorrect upi id!");
					System.out.println("Try again/Exit: ");
					int choice5 = s.nextInt();
					if(choice5==1) {
						login();
					}
					else if(choice5==2) {
						System.exit(0);
					}
				}
				break;
			case 3:
				System.out.println(plans[2]);
				System.out.print("Enter your payment mode: upi📱/debit💳: ");
				String pchoice2 = s.next();
				
				if(pchoice2.equals("1")) {
					System.out.print("Enter your upi id: ");
					String upiidin = s.next();
						if(upiidin.equals(upi)) {
							System.out.print("Enter your upi pin: ");
							String upinin = s.next();
							if(upinin.equals(upin)) {
								if(standard<=accbl) {
									System.out.println("Payment successfull, account created✅!");
									System.out.println("You will now be redirected to login page🔄!......");
									login();
								}
								else {
									System.err.println("Insufficient bank balance!");
									System.out.println("Try again/Exit: ");
									int choice5 = s.nextInt();
									if(choice5==1) {
										login();
									}
									else if(choice5==2) {
										System.exit(0);
									}
								}
							}
							else {
								System.err.println("❌Incorrect upi pin!");
								System.out.println("Try again/Exit: ");
								int choice5 = s.nextInt();
								if(choice5==1) {
									login();
								}
								else if(choice5==2) {
									System.exit(0);
								}
							}
						}
				}
				else {
					System.err.println("❌Incorrect upi id!");
					System.out.println("Try again/Exit: ");
					int choice5 = s.nextInt();
					if(choice5==1) {
						login();
					}
					else if(choice5==2) {
						System.exit(0);
					}
				}
				break;
			case 4:
				System.out.println(plans[3]);
				System.out.print("Enter your payment mode: upi📱/debit💳: ");
				String pchoice3 = s.next();
				
				if(pchoice3.equals("1")) {
					System.out.print("Enter your upi id: ");
					String upiidin = s.next();
						if(upiidin.equals(upi)) {
							System.out.print("Enter your upi pin: ");
							String upinin = s.next();
							if(upinin.equals(upin)) {
								if(premium<=accbl) {
									System.out.println("Payment successfull, account created✅!");
									System.out.println("You will now be redirected to login page🔄!......");
									login();
								}
								else {
									System.err.println("Insufficient bank balance!");
									System.out.println("Try again/Exit: ");
									int choice5 = s.nextInt();
									if(choice5==1) {
										login();
									}
									else if(choice5==2) {
										System.exit(0);
									}
								}
							}
							else {
								System.err.println("❌Incorrect upi pin!");
								System.out.println("Try again/Exit: ");
								int choice5 = s.nextInt();
								if(choice5==1) {
									login();
								}
								else if(choice5==2) {
									System.exit(0);
								}
							}
						}
				}
				else {
					System.err.println("❌Incorrect upi id!");
					System.out.println("Try again/Exit: ");
					int choice5 = s.nextInt();
					if(choice5==1) {
						login();
					}
					else if(choice5==2) {
						System.exit(0);
					}
				}
				break;
			case 5:
				System.out.println("Exited!");
				System.exit(0);
		}
		
	}
	
	public static void main(String[] args) {
		greet();
		login();
		
	}
}
