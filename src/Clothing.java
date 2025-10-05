
    class Clothing extends Product {

    String size;

        public Clothing(String size,String name,double price) {
            super(name,price);
            this.size = size;
        }

        @Override
        public void displayinfo() {
            super.displayinfo();
            System.out.println("Geyim Məhsulu " + name);
            System.out.println("Ölçü " + size);
            System.out.println("Qiymət" + price);
        }
    }
