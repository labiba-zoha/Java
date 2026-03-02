
    class Fifa {
        int noOfGoals;
        String venue;
        static int havingWorldCups = 0;

        Fifa() {
            System.out.println("Who will be winner?");
        }

        Fifa(int noOfGoals, String venue) {
            this();
            this.noOfGoals = noOfGoals;
            this.venue = venue;
        }

        @Override
        public String toString() {
            return "[Fifa -> noOfGoals: " + noOfGoals + ", venue:" + venue + "]";
        }
    }

    class BrazilFans extends Fifa {
        int havingWorldCups = 0;

        BrazilFans(int noOfGoals, String venue, int havingWorldCups) {
            super(noOfGoals, venue);
            System.out.println("Brazil will win");
            this.havingWorldCups = havingWorldCups;
        }

        void incrementWorldCups() {
            this.havingWorldCups++;
        }

        @Override
        public String toString() {
            return "BrazilFans -> " + super.toString() + ", havingWorldCups:" + havingWorldCups;
        }
    }

    class ArgentinaFans extends Fifa {
        int havingWorldCups = 0;

        ArgentinaFans(int noOfGoals, String venue, int havingWorldCups) {
            super(noOfGoals, venue);
            System.out.println("Argentina will win");
            this.havingWorldCups = havingWorldCups;
        }

        void incrementWorldCups() {
            this.havingWorldCups++;
        }

        @Override
        public String toString() {
            return "ArgentinaFans -> " + super.toString() + ", havingWorldCups:" + havingWorldCups;
        }
    }

     class love {
        public static void main(String[] args) {
            ArgentinaFans argentina = new ArgentinaFans(10, "Qatar", 2);
            BrazilFans brazil = new BrazilFans(7, "Qatar", 5);
            System.out.println(argentina.toString());
            System.out.println(brazil.toString());

            if (argentina.noOfGoals > brazil.noOfGoals) {
                argentina.incrementWorldCups();
                //System.out.println("Argentina will win");
            } else {
                brazil.incrementWorldCups();
                //System.out.println("Brazil will win");
            }

            System.out.println(argentina.toString());
            System.out.println(brazil.toString());


        }
    }


