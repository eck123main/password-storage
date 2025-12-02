import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        passwordStore store = new passwordStore();

        System.out.println("Password manager");

        while (true) {
            System.out.println("\n1. Add a password");
            System.out.println("2. View passwords");
            System.out.println("3. Exit");

            System.out.print("Option: ");
            String option = sc.nextLine();

            if (option.equals("1")) {
                System.out.print("Website name: ");
                String website = sc.nextLine();
                passwordEntry check = store.searchWebsite(website);

                if (check != null) {
                    System.out.println("Password for that website exists already, please try another site");
                    continue;
                }


                System.out.print("Username: ");
                String user = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                store.addEntry(website, user, pass);
                System.out.println("Added details");

            } else if (option.equals("2")) {
                while (true) {

                    System.out.println("\n1. View all passwords");
                    System.out.println("2. Search for a specific website");
                    System.out.print("Choose an option: ");
                    String subOption = sc.nextLine();

                    if (subOption.equals("1")) {
                        for (passwordEntry e : store.getEntries()) {
                            System.out.println(e.getWebsite() + " | " + e.getUsername() + " | " + e.getPassword());
                        }
                        break;

                    } else if (subOption.equals("2")) {
                        System.out.print("Website name: ");
                        String websiteName = sc.nextLine();
                        passwordEntry name = store.searchWebsite(websiteName);

                        if (name != null) {
                            System.out.println("Result:" + name.getWebsite() + " | " + name.getUsername() + " | " + name.getPassword());
                        } else {
                            System.out.println("No website found with that name");
                        }
                        break;
                    } else {
                        System.out.println("Invalid choice please try again");

                    }
                }



            } else if (option.equals("3")) {
                store.saveToFile();
                System.out.println("Exiting");
                break;

            } else {
                System.out.println("Invalid choice please try again");
            }
        }
    }
}
