
class Technology extends Product {
    int warrytyperiod;

         public Technology(int warrytyperiod,String name,double price) {
             super(name,price);
             this.warrytyperiod = warrytyperiod;
         }


    @Override
    void displayinfo() {
       public void displayinfo ();
        System.out.println("💻 Texnologiya Məhsulu: " + name);
        System.out.println("Zəmanət Müddəti: " + warrytyperiod + " il");
        System.out.println("Qiymət: $" + price);


    }
}
