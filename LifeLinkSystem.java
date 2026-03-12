import java.util.*;

public class LifeLinkSystem {

    static Scanner sc = new Scanner(System.in);

    static String name;
    static String email;
    static String password;
    static String role;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LifeLink Blood Donation System =====");
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Donate Blood");
            System.out.println("4. Request Blood");
            System.out.println("5. Hospital Appointment");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    signup();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    donateBlood();
                    break;

                case 4:
                    requestBlood();
                    break;

                case 5:
                    hospitalBooking();
                    break;

                case 6:
                    System.out.println("Thank you for using LifeLink ❤️");
                    System.exit(0);

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    static void signup() {

        System.out.println("\n--- Sign Up ---");

        System.out.print("Enter Full Name: ");
        name = sc.nextLine();

        System.out.print("Enter Email: ");
        email = sc.nextLine();

        System.out.print("Create Password: ");
        password = sc.nextLine();

        System.out.print("Register As (Donor/Receiver): ");
        role = sc.nextLine();

        System.out.println("Account created successfully!");
    }

    static void login() {

        System.out.println("\n--- Login ---");

        System.out.print("Enter Email: ");
        String loginEmail = sc.nextLine();

        System.out.print("Enter Password: ");
        String loginPass = sc.nextLine();

        if (loginEmail.equals(email) && loginPass.equals(password)) {
            System.out.println("Login successful! Welcome " + name);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    static void donateBlood() {

        System.out.println("\n--- Donor Registration ---");

        System.out.print("Enter Blood Group (A+, B+, O+, AB+): ");
        String bloodGroup = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Last Donation Date: ");
        String date = sc.nextLine();

        System.out.println("Donor registered successfully!");
        System.out.println("Please book hospital appointment.");
    }

    static void requestBlood() {

        System.out.println("\n--- Blood Request ---");

        System.out.print("Patient Name: ");
        String patient = sc.nextLine();

        System.out.print("Hospital Name: ");
        String hospital = sc.nextLine();

        System.out.print("Blood Group Needed: ");
        String blood = sc.nextLine();

        System.out.print("Units Required: ");
        int units = sc.nextInt();
        sc.nextLine();

        System.out.print("Contact Number: ");
        String phone = sc.nextLine();

        System.out.println("Blood request submitted successfully!");
    }

    static void hospitalBooking() {

        System.out.println("\n--- Select Hospital ---");

        System.out.println("1. Apollo Hospital - Hyderabad");
        System.out.println("2. Yashoda Hospital - Secunderabad");
        System.out.println("3. KIMS Hospital - Kukatpally");

        System.out.print("Choose hospital: ");
        int hospitalChoice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter preferred time slot: ");
        String time = sc.nextLine();

        switch (hospitalChoice) {

            case 1:
                System.out.println("Appointment confirmed at Apollo Hospital at " + time);
                break;

            case 2:
                System.out.println("Appointment confirmed at Yashoda Hospital at " + time);
                break;

            case 3:
                System.out.println("Appointment confirmed at KIMS Hospital at " + time);
                break;

            default:
                System.out.println("Invalid hospital selection.");
        }
    }
}