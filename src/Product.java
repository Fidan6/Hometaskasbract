public abstract class Product {

    String name;
    double price;

    // Konstruktor
    public Product(String name, double price) {
        this.name = name;
        this.price = price;

    }

    public void applydiscount(double percent){
        price=price-(price*price /100);

    }


    abstract void displayinfo();
}