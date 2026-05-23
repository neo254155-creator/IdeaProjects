import java.io.*;
import java.util.*;

class Acc implements Serializable {
    String accno;
    String name;
    double balance;

    Acc() {}

    Acc(String a, String n, double b) {
        accno = a;
        name = n;
        balance = b;
    }

    public String toString() {
        return "Account No: " + accno + "\nName: " + name + "\nBalance: " + balance + "\n";
    }
}

public class SCCollection1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Acc acc = null;
        HashMap<String, Acc> hm = new HashMap<>();

        
        try (FileInputStream fis = new FileInputStream("Accounts.txt");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            int count = ois.readInt();
            for (int i = 0; i < count; i++) {
                acc = (Acc) ois.readObject();
                System.out.println(acc);
                hm.put(acc.accno, acc);
            }
        } catch (Exception e) {
            System.out.println("No existing accounts found");
        }

        int choice;
        String accno, name;
        double balance;

        do {
            System.out.println("\nmenu");
            System.out.println("1. Create Account");
            System.out.println("2. Delete Account");
            System.out.println("3. View Account");
            System.out.println("4. View All Accounts");
            System.out.println("5. Save Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
         

            switch (choice) {
                case 1:
                    System.out.println("Enter Details: Accno, Name, Balance");
                    accno = sc.nextLine();
                    name = sc.nextLine();
                    balance = sc.nextDouble();
                   acc = new Acc(accno, name, balance);
                    hm.put(accno, acc);
                    System.out.println("Account Created for " + name);
                    break;

                case 2:
                    System.out.println("Enter Accno");
                    accno = sc.nextLine();
                    hm.remove(accno);
                    System.out.println("Account deleted");
                    break;

                case 3:
                    System.out.println("Enter Accno");
                    accno = sc.nextLine();
                    acc = hm.get(accno);
                    System.out.println(acc != null ? acc : "account not found");
                    break;

                case 4:
                    for (Acc x : hm.values())
                        System.out.println(x);
                    break;

                case 5:
                case 6:
                    try (FileOutputStream fos = new FileOutputStream("Accounts.txt");
                         ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                        
                        for (Acc x : hm.values())
                            oos.writeObject(x);
                        System.out.println("account saved");
                    }
                    break;
            }
        } while (choice != 6);

        sc.close();
    }
}