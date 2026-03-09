import java.util.Scanner;
class Shop {
    String shopName;

    void getShop(String name) {
        shopName = name;
    }
}

class Eshop extends Shop {
    String website;

    void getWebsite(String site) {
        website = site;
    }

    void show() {
        System.out.println("Shop Name : " + shopName);
        System.out.println("Website   : " + website);
    }
}

public class Main11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Eshop e = new Eshop();

        System.out.print("Enter Shop Name: ");
        String s1 = sc.nextLine();
        e.getShop(s1);

        System.out.print("Enter Website: ");
        String s2 = sc.nextLine();
        e.getWebsite(s2);

        e.show();

        sc.close();
    }
}