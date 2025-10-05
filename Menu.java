import java.util.Scanner;

public class Menu {
    // Deklarasi warna & style untuk output
    public static final String YELLOW = "\u001B[33m";  
    public static final String RESET = "\u001B[0m";   
    public static final String BOLD = "\u001B[1m";     
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel global untuk menyimpan total
        boolean orderAgain = true;
        int grandTotalFood = 0;
        String addFood = "";
        int grandTotalDrink = 0;
        String addDrink = "";

        // Opening
        System.out.println("====== Welcome to the restaurant Shevaarza ======");
        System.out.print("\nHello, what is your name: " + RESET);
        String name = input.nextLine();
        System.out.println(YELLOW + BOLD + "\nThank you for coming to Restaurant Shevaarza, " + name + RESET);
        System.out.println("Can I help you Mr " + YELLOW + BOLD + name + RESET);

        // Main loop
        while (orderAgain) {
            System.out.print("\nDo you want to continue (Yes or No): ");
            String lanjut = input.nextLine();

            if (lanjut.equalsIgnoreCase("Yes")) {
                System.out.println("\nWhat do you want, Food or Drink?");
                System.out.println("1. Food");
                System.out.println("2. Drink");
                System.out.print("You can choose 1 or 2: ");
                int category = input.nextInt();

                // ================= FOOD ==================
                if (category == 1) {
                    boolean moreFood = true;

                    while (moreFood) {
                        System.out.println("\n===== Food Menu ======");
                        System.out.println("1. Nasi Goreng - 13.000");
                        System.out.println("2. Rawon       - 25.000");
                        System.out.println("3. Pecel       - 15.000");
                        System.out.println("4. Soto Daging - 20.000");
                        System.out.print("Choose (1-4): ");
                        int foodChoice = input.nextInt();

                        String foodName = "";
                        int price = 0;

                        switch (foodChoice) {
                            case 1: foodName = "Nasi Goreng"; price = 13000; break; 
                            case 2: foodName = "Rawon"; price = 25000; break; 
                            case 3: foodName = "Pecel"; price = 15000; break; 
                            case 4: foodName = "Soto Daging"; price = 20000; break; 
                            default: 
                                System.out.println("Invalid Food Choice!!"); 
                                continue;
                        }

                        // Pilih ukuran makanan
                        System.out.println("\n====== Food Size ======");
                        System.out.println("1. Small  - Normal");
                        System.out.println("2. Medium - Normal + 5.000");
                        System.out.println("3. Large  - Normal + 12.000");
                        System.out.print("Choose size (1-3): ");
                        int sizeFood = input.nextInt();

                        // Jumlah makanan
                        System.out.print("How many do you need: ");
                        int qty = input.nextInt();

                        int totalFood = price * qty;

                        if (sizeFood == 2) totalFood += 5000;
                        else if (sizeFood == 3) totalFood += 12000;

                        // Update grand total
                        grandTotalFood += totalFood;
                        addFood += foodName + " ,";

                        // Cetak bill makanan
                        System.out.println("\n===== Food Bill =====");
                        System.out.println("Your Order   : " + foodName);
                        System.out.println("Quantity     : " + qty);
                        System.out.println("Total Price  : " + totalFood);
                        System.out.println("----------------------------------------");
                        System.out.println("Grand Total  : " + grandTotalFood);
                        System.out.println("All Food     : " + addFood);

                        input.nextLine(); // flush enter

                        // Tanya lagi
                        boolean validAnswer = false;
                        while (!validAnswer) {
                            System.out.print("Do you want to order another food? (Yes or No): ");
                            String again = input.nextLine();

                            if (again.equalsIgnoreCase("Yes")) {
                                moreFood = true;
                                validAnswer = true;
                            } else if (again.equalsIgnoreCase("No")) {
                                moreFood = false;
                                validAnswer = true;
                            } else {
                                System.out.println("Invalid input, please type Yes or No!");
                            }
                        }
                    }

                // ================= DRINK ==================
                } else if (category == 2) {
                    boolean moreDrink = true;

                    while (moreDrink) {
                        System.out.println("\n===== Drink Menu ======");
                        System.out.println("1. Orange Juice - 10.000");
                        System.out.println("2. Iced Tea     - 7.000");
                        System.out.println("3. Hot Tea      - 7.000");
                        System.out.println("4. Melon Juice  - 15.000");
                        System.out.print("Choose (1-4): ");
                        int drinkChoice = input.nextInt();

                        String drinkName = "";
                        int price = 0;

                        switch (drinkChoice) {
                            case 1: drinkName = "Orange Juice"; price = 10000; break; 
                            case 2: drinkName = "Iced Tea"; price = 7000; break; 
                            case 3: drinkName = "Hot Tea"; price = 7000; break; 
                            case 4: drinkName = "Melon Juice"; price = 15000; break; 
                            default: 
                                System.out.println("Invalid Drink Choice!!"); 
                                continue;
                        }

                        // Pilih ukuran minuman
                        System.out.println("\n====== Drink Size ======");
                        System.out.println("1. Small  - Normal");
                        System.out.println("2. Medium - Normal + 3.000");
                        System.out.println("3. Large  - Normal + 5.000");
                        System.out.print("Choose size (1-3): ");
                        int sizeDrink = input.nextInt();

                        // Jumlah minuman
                        System.out.print("How many do you need: ");
                        int qtyDrink = input.nextInt();

                        int totalDrink = price * qtyDrink;

                        if (sizeDrink == 2) totalDrink += 3000;
                        else if (sizeDrink == 3) totalDrink += 5000;

                        // Update grand total
                        grandTotalDrink += totalDrink;
                        addDrink += drinkName + " ,";

                        // Cetak bill minuman
                        System.out.println("\n===== Drink Bill =====");
                        System.out.println("Your Order   : " + drinkName);
                        System.out.println("Quantity     : " + qtyDrink);
                        System.out.println("Total Price  : " + totalDrink);
                        System.out.println("---------------------------------------------------");
                        System.out.println("Grand Total  : " + grandTotalDrink);
                        System.out.println("All Drinks   : " + addDrink);

                        input.nextLine(); // flush enter

                        // Tanya lagi
                        boolean validAnswer = false;
                        while (!validAnswer) {
                            System.out.print("Do you want to order another drink? (Yes or No): ");
                            String again = input.nextLine();

                            if (again.equalsIgnoreCase("Yes")) {
                                moreDrink = true;
                                validAnswer = true;
                            } else if (again.equalsIgnoreCase("No")) {
                                moreDrink = false;
                                validAnswer = true;
                            } else {
                                System.out.println("Invalid input, please type Yes or No!");
                            }
                        }
                    }
                }

            } else if (lanjut.equalsIgnoreCase("No")) {
                System.out.println("\nThank you for coming sir!");
                orderAgain = false;
            } else {
                System.out.println("Invalid input, please type Yes or No!");
            }
        }

        // Cetak summary akhir
        System.out.println(RED + "\n====== FINAL SUMMARY ======" + RESET);
        System.out.println(GREEN +"Foods  : " + addFood);
        System.out.println("Total Food Bill  : " + grandTotalFood);
        System.out.println("Drinks : " + addDrink);
        System.out.println("Total Drink Bill : " + grandTotalDrink);
        System.out.println("--------------------------------------------------");
        System.out.println("ALL TOTAL        : " + (grandTotalFood + grandTotalDrink + RESET));
        System.out.println(YELLOW +"\nTHANK " + name.toUpperCase()+ " FOR COMING IN SHEVAARZA RESTAURANT ........." + RESET);

        input.close();
    }
}
