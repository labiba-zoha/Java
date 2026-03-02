public class PrivateRec {

        private int height;//memeber or field variable
        private int width;


        public int getHeight()
        {
            return height;
        }
        public void setHeight(int h)
        {
            height=h;
        }
        public int getWidth()
        {
            return width;
        }
        public void setWidth(int w)
        {
            width=w;
        }
        //member methods--verds
        public int getArea() {

            return height * width;
        }

        public int getArea(int w,int h)
        {
            return h*w;
        }


    }


