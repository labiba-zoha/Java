package pakagetwo;

import pakage1.*;

public class BoxTester3 {
    public static void main(String[] args) {
        Boxtwo b = new Boxtwo();
        System.out.println(b.y);
        //we cannot import z anymore as not in same pakage
        //we canot access proteced funvtion as in in same pakage
        //b.arm
    }
}


