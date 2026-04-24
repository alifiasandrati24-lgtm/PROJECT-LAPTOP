import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Laptop laptop;
        LaptopUser user;

        System.out.println("Pilih Laptop:");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Pilihan: ");
        int pilih = input.nextInt();
        input.nextLine();

        if (pilih == 1) {
            laptop = new Lenovo();
        } else if (pilih == 2) {
            laptop = new Toshiba();
        } else {
            laptop = new MacBook();
        }

        user = new LaptopUser(laptop);

        String perintah;

        do {
            System.out.println("\nON | OFF | UP | DOWN | EXIT");
            System.out.print("Input: ");
            perintah = input.nextLine();

            switch (perintah.toUpperCase()) {
                case "ON":
                    user.turnOnLaptop();
                    break;
                case "OFF":
                    user.turnOffLaptop();
                    break;
                case "UP":
                    user.makeLaptopLouder();
                    break;
                case "DOWN":
                    user.makeLaptopSilence();
                    break;
            }

        } while (!perintah.equalsIgnoreCase("EXIT"));

        input.close();
    }
}