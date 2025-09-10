//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public int factorial(int n) {
        if(n== 0 || n == 1) return 1;

        return factorial(n-1) * n;

    }

    public static void main(String[] args) {

        System.out.println("Calculate the factorial of a number!");

        Main main = new Main();

        System.out.println("The factorial is: " + main.factorial(8));
    }
}