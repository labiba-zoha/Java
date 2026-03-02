package pakagetwo;

public class Point {

        private int x;
        private int y;

        public Point(int x,int y) {
            this.x = x;
            this.y=y;
        }

        public Point() {
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }
        public double distance(Point a)
        {
           return (this.x-a.x)*(this.x-a.x)+(this.y-a.y)*(this.y-a.y);

        }
    }



