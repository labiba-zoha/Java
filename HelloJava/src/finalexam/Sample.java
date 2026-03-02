package finalexam;



    interface Sample {
        int x = 10;
        void sample();
    }

     class Outer {
        public static void main(String[] args) {


            // code 1: create object of class Inner from Outer class
            Outer o=new Outer();
            Outer.Inner oj1=o.new Inner();
            System.out.println(oj1.a+" "+ oj1.b);
            //or
            o.inner();

            SampleClass s=new SampleClass();
            s.sample();
            //code 2: write anonymous inner class here
            //print a and b
            Sample w=new Sample() {
                @Override
                public void sample() {


                    System.out.println( " a nd b+"+oj1.a+" "+oj1.b);
                }
            };
            w.sample();
        }
        public void inner() {


            Inner obj = new Inner();
            System.out.println(obj.a +" " +obj.b);
        }
        class Inner {
            int a = 100;
            double b = 10.0;
        }
    }
    class SampleClass implements Sample{
        @Override
        public void sample(){
            System.out.println("sample is="+x);
        }
    }


