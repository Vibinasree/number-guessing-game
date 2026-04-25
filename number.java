import java.util.*;
public class number {
    public static void main(String args[]){
    while(true){
        Scanner t = new Scanner(System.in);
        int randnum = (int)(Math.random() * 100);
        int guesses[]= new int[10];
        int number,d=10;
        boolean won=false;
        for(int i=0;i<guesses.length;i++){
                number=t.nextInt();
                if(number==randnum){
                  System.out.println("YAY! you have won");
                  won=true;
                    break;
                }
                else if(number>randnum){
                            System.out.println("The number is greater");
                          }
                else{
                        System.out.println("The number is lesser");
                        
                    }
                          System.out.println("OOpS! try again"+d--+"chances left");
                }
                    System.out.println("Do you want to replay or exit");
                     String replay=t.next();
                     if(!"replay".equalsIgnoreCase(replay)){
                                             break;
                             }
                }
      }

 }
