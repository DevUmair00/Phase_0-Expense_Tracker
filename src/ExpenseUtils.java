import java.util.Scanner;

public class ExpenseUtils {


    public double calculateTotal(double amounts[] , int count){
        double total = 0;
        for(int i=0 ; i<count ; i++){
            total += amounts[i];
        }
        return total;
    }

    public int findHighestIndex(double amounts[] , int count){
        int greatest = 0;
        for (int i = 0; i < count; i++) {
            if (amounts[i] > amounts[greatest]) greatest = i;
        }
        return greatest;
    }

    public int findLowestIndex(double amounts[], int count){
        int lowest = 0;
        for (int i = 0; i < count; i++) {
            if (amounts[i] < amounts[lowest]) lowest = i;
        }
        return lowest;
    }

}
