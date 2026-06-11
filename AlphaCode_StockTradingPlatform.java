import java.util.Scanner;
public class StockTradingPlatform {

  
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        int shares = 0;
        double stockPrice = 100.0;

        while (true) {
            System.out.println("\n1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("How many shares to buy? ");
                    int buy = sc.nextInt();
                    shares += buy;
                    System.out.println("Purchased successfully.");
                    break;

                case 2:
                    System.out.print("How many shares to sell? ");
                    int sell = sc.nextInt();

                    if (sell <= shares) {
                        shares -= sell;
                        System.out.println("Sold successfully.");
                    } else {
                        System.out.println("Not enough shares.");
                    }
                    break;

                case 3:
                    System.out.println("Total Shares: " + shares);
                    System.out.println("Portfolio Value: $" + (shares * stockPrice));
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

        
    }