 class CrazyVars {
    static int i;
    int j;

   static void  incrementI(){
        CrazyVars.i++;
        //this.j++;

    }

    void incrementJ(){
        this.j++;
    }
}
  class Execution{
     public static void main(String[] args){
         CrazyVars workerOne = new CrazyVars();
         CrazyVars workerTwo = new CrazyVars();
         workerOne.incrementI();
         workerTwo.incrementJ();
         workerTwo.incrementI();
         workerOne.incrementJ();
         System.out.println(workerOne.i + workerTwo.j);
     }
 }
