import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int start = 0;
        int end = 1;
        int result;
        System.out.print(start + " " + end + " ");
        for (int i = 2; i < n; i++) {
            result = start + end;
            System.out.print(result + " ");
            start = end;
            end = result;
        }
    }
}