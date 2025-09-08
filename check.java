// check password and username

import java.util.Scanner;

class Personal {
    private String user;
    int pin;

    public Personal(String user, int pin) {
        this.user = user;
        this.pin = pin;
    }

    public void display() {
        try {

            if (user.equals("Shaju0093") && pin == 1230) {
                System.out.println("Successfully Logined!");
                System.out.println("Welcome Dear ," + user + " have a nice day!");
            }

            else {
                System.out.println("** Invalid username or password **");
            }
        } catch (Exception e) {
            System.out.println("** Invalid data type**");
        }
    }
}

public class check {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your user name:");
        String usr = sc.nextLine();
        System.out.print("Enter your pin number:");
        int pin = sc.nextInt();
        Personal p = new Personal(usr, pin);
        p.display();

    }
}