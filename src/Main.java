//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Clothing tshirt=new Clothing("xl","T shirt",35);
        tshirt.applydiscount(15);
        tshirt.displayinfo();
        System.out.println();

        Technology smartphone = new Technology("2", "Smartphone",790);
        smartphone.applydiscount(20);
        smartphone.displayinfo();


    }
}