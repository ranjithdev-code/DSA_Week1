import java.util.Scanner;

class Mark{
  public static void main(String[] args){
  Scanner input = new Scanner(System.in);
  int Mark = input.nextInt();
  if(Mark>=90){
    System.out.println("Grade A");
  } else if(Mark>=80){
    System.out.println("Grade B");
  } else if(Mark>=60){
    System.out.println("Grade C");
  } else if(Mark>=35){
    System.out.println("Grade D");
  } else {
    System.out.println("Grade F");
  }
}
}