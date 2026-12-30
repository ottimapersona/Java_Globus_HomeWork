package Arrays_and_Loops_17;

public class Loop {
    public static void main (String[] args){
        int i = 10;
         while (true){
           if (i % 2 != 0 && i % 7 == 0){
               break;
           }
          i ++;
       }
         System.out.println("Результат:" + i);
    }
}
