import java.util.Scanner;
import java.util.Random;
public class MyProject {
  public static String NameTarot(String name){
  if (5 > name.length()){
    return "XIV Temperance \nThis represents balance, moderation, patience";
  }else if( (5 <= name.length()) && (name.length() <= 8)){
    return "IV The Emperor \nThis represents authority, structure, stability, and leadership. ";
  }else{
    return "I The Magician \nThis represents willpower, skill, and turning ideas into action.";
  }
  }
  public static String CurseTarot(int curse){
  if (3 >= curse){
    return "XXI The World: \nWOW that was quick... You will experience fufillment and perphaps a feeling of wholeness";
  }else if (curse > 20 ){
    return "IX The Hermit: \n You seek wisdom, I believe you will find it through self reflection";
  }else{
    return "VIII Strength: \nYou are shown to have patience and inner strength where others have self doubt";
  } 
  }
  public static void main(String[] args){
    Scanner abcd = new Scanner(System.in);
    Random rand = new Random();
    int num = rand.nextInt(150) + 1;
    System.out.println("Welcome! Today you will be recieving 3 Tarot readings. Please enter your first name:");
    String efg = abcd.next(); 
    abcd.nextLine();
    System.out.println("Hello " + efg + " your first card is " + NameTarot(efg));
    System.out.println("Now I want you to guess what number I am thinking of:");
    int run = 0;
    int lmnop =0;
    while(lmnop != num){
      if(abcd.hasNextInt()){
        lmnop = abcd.nextInt();
        if(lmnop > num){
          System.out.println("The number is lower");
          run++;
          System.out.println("Try Again!");
        }else if (lmnop < num){
          System.out.println("The number is higher!!!!");
          run++;
          System.out.println("Try Again!");
        }
      }else{
        System.out.println("That's not a number... maybe your second card reading should be the first Major Arcana");
        abcd.next();
      }
    }
    System.out.println("You guessed it. Thank you for playing " + efg);
    System.out.println("Your second card is " + CurseTarot(run));
    System.out.print("\n Now in true Tarot reading fashion, choose your card by picking a number 1 to 3");
    switch(abcd.nextInt()){
      case 1:
        System.out.print("XX Judgement. Thank you for playing! That was your third card!");
        break;
      case 2:
        System.out.print("Thank you for playing! X Wheel of Fortune is your last card!");
        break;
      case 3:
        System.out.println("Your final card is III The Empress! Thank you for playing!");
        break;
      default: 
        System.out.println("Thank you! even though you picked nothing. You'll just get no reading");
        break;
    }
    abcd.close(); 
  }
}
