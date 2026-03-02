public class Cake {

        protected String name;
        protected double rate;

        public Cake(String n, double r) {
            name = n;
            rate = r;
        }

        public double calcPrice() {
            System.out.println("Print the calculated price.");
            return 0; // Placeholder return value
        }

        public void printDetails() {
            System.out.println("Name: " + name);
            System.out.println("Rate: " + rate);
        }
    }

    class OrderCake extends Cake {
        double weight;

        public OrderCake(String n, double r, double w) {
            super(n, r);
            weight = w;
        }

        @Override
        public double calcPrice() {
            double totalPrice = rate * weight;
            //System.out.println("Total Price: " + totalPrice);
            return totalPrice;
        }

        @Override
        public void printDetails() {
            double total=this.calcPrice();
            super.printDetails();
            System.out.println("Weight: " + weight);
            System.out.println("total="+total);
        }
    }

    class ReadymadeCake extends Cake {
        int quantity;

        public ReadymadeCake(String n, double r, int q) {
            super(n, r);
            quantity = q;
        }

        @Override
        public double calcPrice() {
            double totalPrice = rate * quantity;
            //System.out.println("Total Price: " + totalPrice);
            return totalPrice;
        }

        @Override
        public void printDetails() {
            double total=this.calcPrice();
            super.printDetails();
            System.out.println("Quantity: " + quantity);

            System.out.println("total="+total);

        }
    }

    class caketest {
        public static void main(String[] args) {
            Cake[] cakes = new Cake[3];

            cakes[0] = new OrderCake("OrderCake", 150, 3);
            cakes[1] = new OrderCake("OrderCake2", 200, 2);
            cakes[2] = new ReadymadeCake("ReadymadeCake", 200, 2);

            for (int i = 0; i < cakes.length; i++) {
                cakes[i].printDetails();
            }
        }
    }


