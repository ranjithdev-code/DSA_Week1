import java.util.Scanner;
class Switch{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int Size = input.nextInt();
    switch(Size){
      case 29:
        System.out.println("Small");
        break;
      case 30:
        System.out.println("Medium");
        break;
      case 38:
        System.out.println("Large");
        break;
        case 42:
        System.out.println("Extra Large");
        break;
      default:
        System.out.println("Invalid Size");
    }
  }
}
