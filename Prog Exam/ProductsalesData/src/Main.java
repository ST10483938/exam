
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int[][] productSales = {{300, 150, 700},
                {250, 200, 600}};

                Scanner sc = new Scanner(System.in);
                int totalSales = sc.nextInt();
                double avgSales = sc.nextInt();
                int maxSales = sc.nextInt();
                int minSales = sc.nextInt();


                System.out.println("PRODUCT SALES REPORT - 2025");
                System.out.println("-----------------------------");
                System.out.println("Total sales:  " + totalSales);
                System.out.println("Average sales:  " + avgSales);
                System.out.println("Maximum sales:  " + maxSales);
                System.out.println("Minimum sales:  " + minSales);
                System.out.println("-------------------------------");

                sc.close();
            }
        }