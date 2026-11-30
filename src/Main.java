import java.util.*;


public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        ExpenseUtils ex = new ExpenseUtils();

        String[] names = new String[100];
        double[] amounts = new double[100];
        int count = 0;

        while (true)
        {
            int option = 0;
            option = menu(sc);
            if(option == 1) {
                count = addExpense(sc , names , amounts , count);
            }
            else if(option == 2) {
                viewAll(count , amounts, names);
            }
            else if (option == 3){
                if (count == 0) {
                    System.out.println("No expenses available....");
                    continue;
                }
                double total = ex.calculateTotal(amounts , count);
                System.out.println("Total : " + total);
            }
            else if (option == 4) {
                int greatest = ex.findHighestIndex(amounts , count);
                System.out.printf("Name : %-10s  :  Amount : %6.2f %n" , names[greatest] , amounts[greatest]);
            }
            else if (option == 5) {
                int lowest = ex.findLowestIndex(amounts , count);
                System.out.printf("Name : %-10s  :  Amount : %6.2f %n" , names[lowest] , amounts[lowest]);
            }
            else if (option == 6) break;
            else System.out.println("Enter Valid Option (1-6).......");

        }

        sc.close();
    }

    public static int menu(Scanner sc)
    {
        int option = 0;
        System.out.println("\n1. Add");
        System.out.println("2. View All");
        System.out.println("3. Total");
        System.out.println("4. Highest");
        System.out.println("5. Lowest");
        System.out.println("6. Exit");
        System.out.print("Enter Your Choice : ");
        option = sc.nextInt();
        System.out.println("\n");
        sc.nextLine();
        return option;
    }

    public static void viewAll(int count, double amounts[], String names[]){

        if (count == 0) {
            System.out.println("No expenses available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.printf("Name : %-10s  :  Amount : %6.2f %n" , names[i] , amounts[i]);
        }
    }


    public static int addExpense(Scanner sc , String names[] , double amounts[] , int  count){


        if (count >= names.length) {
            System.out.println("Expense storage is full.");

            return count;
        }

        System.out.print("Enter name : ");
        names[count] = sc.nextLine();
        System.out.print("Enter amount : ");
        amounts[count] = sc.nextDouble();
        sc.nextLine();

        return count + 1;
    }
}
