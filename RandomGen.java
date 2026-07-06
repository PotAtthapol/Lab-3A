
public class RandomGen {
    public static void main(String[] args) {
        
    int dice, Lottery,Temp;
    double flo, sc;

    dice = (int)(Math.random() * 6) + 1;
    System.out.println("Dice roll(1-6):" + dice);
    Lottery = (int)(Math.random() * 100) + 1;
    System.out.println("Second num:" + Lottery);
    Temp = (int)(Math.random() * 11) -8;
    System.out.println("Temp adjustment (-5~5):" + Temp);
    flo = (Math.random());
    System.out.printf("Random double [0,1):%.4f", flo);
    sc = Math.random() * (20.0 - 10.0)+ 10.0;
    System.out.printf("\nScaled to [10.0, 20.0]:%.2f", sc);



    }
    
}


/*int dice;

ในวงเล็บจะใช้เป็นคำนวณ (max - min + 1) + min
from the dice in () is 6.

*/