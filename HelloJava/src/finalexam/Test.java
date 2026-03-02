package finalexam;



public class Test{
  public static   int TestA() throws Exception{
        throw new Exception("Exception has been thrown from TestA");
        //System.out.println("Don't forget me!");//erroe if written
       // return 0;//error if wriien
    }
   public static void TestB() throws Exception{


          int a = TestA();//it throws error so the flow goes to main try catch

        if(a == 0){
            System.out.println("Exception in TestB: a is zero.");
        }
        else{
            System.out.println("You should figure out the value of a: " + a);
            throw new Exception("Exception from else clause in TestB");
        }
        return;
    }
   public static boolean TestC(boolean val) throws Exception{
        if(val == false){
            throw new Exception("Exception in TestC");
        }
        return false;
    }
    public static void main(String []args){
        try{
            TestC(false);
        }
        catch(Exception e){
            System.out.println(e);
            try{
                TestB();
            }
            catch(Exception e1){
                System.out.println(e1);
            }
        }
    }
}

