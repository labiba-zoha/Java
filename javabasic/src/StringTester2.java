public class StringTester2 {
    public static void main(String[] args) {
        String first="   Shakib   ";
        String middle=new String(new char[]{'A','l'});
        String last="   Hasan  ";
        String full=first+middle+last;
        System.out.println(full);
        first=first.toLowerCase();
        last=last.toUpperCase();
        System.out.println(first+middle+last);
        first=first.trim();
        last=last.trim();
        System.out.println(first+middle+last);
        last=last.replace('S','c');
        System.out.println(first+last);
        String floatASString=String.valueOf(13.4e+5f);
        System.out.println(floatASString);
        String intAsString=String.valueOf(56);
        System.out.println(intAsString);
        System.out.println(intAsString.length());
        String StrInt="123";
        int toint=Integer.parseInt(StrInt);
        System.out.println(toint+5);
        if(last=="HAcAN")
        {
            System.out.println("number1");
        }
        else
        {
            System.out.println("number2");
        }

    }
}
