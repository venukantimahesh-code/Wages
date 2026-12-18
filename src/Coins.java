import java.util.Scanner;
public class Coins {
    public static void main(String arg []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of flips: ");
        int n = sc.nextInt();
                if (n <= 0) {
                    System.out.println("Enter a positive integer");
                    return;
                }

                int heads = 0;
                int tails = 0;

                for (int i = 1; i <= n; i++) {

                    double random = Math.random();

                    if (random < 0.5) {
                        tails++;
                    } else {
                        heads++;
                    }
                }

                double headPercentage = (heads * 100.0) / n;
                double tailPercentage = (tails * 100.0) / n;

                System.out.println("Heads: " + heads);
                System.out.println("Tails: " + tails);

                System.out.println("Heads Percentage: " + headPercentage + "%");
                System.out.println("Tails Percentage: " + tailPercentage + "%");

                sc.close();
            }
        }

