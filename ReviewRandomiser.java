import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class ReviewRandomiser {
    public static int participantsQuanClass;
    public static ArrayList<Integer> participantsNum = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static Random random = new Random();

    public static void main(String[] args) {
        System.out.print("\nКоличество участников: ");
        int participantsQuan = scanner.nextInt();


        for(int i = 1; i <= participantsNum.length; i++) {
            participantsNum[i] = i;

        }

        int randomised = participantsNum[random.nextInt(participantsNum.length)];
        System.out.println("Мы выбрали номер: " + randomised);
        System.out.println("\n" + participantsNum + "\n");

    }
}

