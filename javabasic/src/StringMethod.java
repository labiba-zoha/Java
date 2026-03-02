public class StringMethod {
    public static void main(String[] args)
    {
        String s1="Labiba binte zoha";
        String s2="Bangladesh";
        String s3="labiba binte zoha";
        int x=s1.length();
        System.out.println(x);
        if(s1.equals(s2))
        {
            System.out.println("equal");
        }
        else
            System.out.println("not euqal");
       boolean y=s1.contains("binte");
        System.out.println(y);
        boolean b=s1.isEmpty();
        System.out.println("b="+b);
        if(s1.equalsIgnoreCase(s3))
        {
            System.out.println("equal");
        }
        else{
            System.out.println("not euqal");
        }
        String First="Labiba ";
        String Middle="binte";
        String last="zoha";
        String Full=First+Middle;
        String Full2=First.concat(last);
        System.out.println(Full);
        System.out.println();
        System.out.println(Full2);
        String upper=Full.toUpperCase();
        System.out.println(upper);
        System.out.println(Full);
        String lower=Full.toLowerCase();
        System.out.println(lower);
        System.out.println(Full);
        boolean b1=First.startsWith("L");
        System.out.println(b1);
                boolean b2=First.endsWith("m");
        System.out.println(b2);
        String[] names={"labiba","bangladesh","female"};
        for(String f:names) {
            System.out.println(f);
        }
        String country="Bangladesh is my country";
        char ch=country.charAt(0);//1
        System.out.println(ch);
        int ch1=country.codePointAt(0);//1
        System.out.println(ch1);
        int pos1=country.indexOf('n');
        System.out.println(pos1);
        int ch2=country.lastIndexOf('B');
        System.out.println(ch2);
         String country1="   Bangladesh is my home  ";
         String count=country1.trim();
        System.out.println(count);
        String t1="this is my home";
        String t2=t1.replace('i','j');
        System.out.println(t1);
        System.out.println(t2);
        String[]t3=t1.split(" ");
        for(String t:t3)
        {
            System.out.println(t);
        }


    }



}
