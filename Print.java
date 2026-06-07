import java.util.Scanner;

class Print {
    public static void main(String[] args) {

        Scanner UserInput = new Scanner(System.in);

        System.out.println("Enter Number, Name & Char");

        int Num = UserInput.nextInt();
       // UserInput.nextLine();

        String Name = UserInput.nextLine();
        char Alpha = UserInput.nextLine().charAt(0);

        System.out.println(Num);
        System.out.println(Name);
        System.out.println(Alpha);
    }
}