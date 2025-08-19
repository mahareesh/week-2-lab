import java.util.Scanner;

public class step1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        int customLength = getStringLength(input);
        System.out.println("Length without using length(): " + customLength);
        sc.close();
    }

    public static int getStringLength(String s) {ṇ
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) {
            return count;
        }
    }
}
