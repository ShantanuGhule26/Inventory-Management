
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        ItemDAO id = new ItemDAO();
        SupplierDAO sd = new SupplierDAO();

        while (true) {
            System.out.println("1 Add Supplier");
            System.out.println("2 Add Item");
            System.out.println("3 Search Item");
            System.out.println("4 Update Stock");
            System.out.println("5 Delete Item");
            System.out.println("6 Join Items & Suppliers");
            System.out.println("7 Total Stock");
            System.out.println("8 Min Max Stock");
            System.out.println("9 Group By Category");
            System.out.println("10 Order By Price");
            System.out.println("11 Exit");
            int ch = x.nextInt();

            if (ch == 1) {
                System.out.print("ID: ");
                int id2 = x.nextInt();
                x.nextLine();
                System.out.print("Name: ");
                String n = x.nextLine();
                System.out.print("Contact: ");
                String c = x.nextLine();
                sd.addSupplier(id2, n, c);
            } else if (ch == 2) {
                System.out.print("ID: ");
                int id2 = x.nextInt();
                x.nextLine();
                System.out.print("Name: ");
                String n = x.nextLine();
                System.out.print("Category: ");
                String c = x.nextLine();
                System.out.print("Supplier ID: ");
                int si = x.nextInt();
                System.out.print("Stock: ");
                int st = x.nextInt();
                System.out.print("Price: ");
                double p = x.nextDouble();
                id.addItem(new Item(id2, n, c, si, st, p));
            } else if (ch == 3) {
                x.nextLine();
                System.out.print("Name: ");
                String n = x.nextLine();
                id.search(n);
            } else if (ch == 4) {
                System.out.print("ID: ");
                int id2 = x.nextInt();
                System.out.print("New Stock: ");
                int s2 = x.nextInt();
                id.updateStock(id2, s2);
            } else if (ch == 5) {
                System.out.print("ID: ");
                int id2 = x.nextInt();
                id.deleteItem(id2);
            } else if (ch == 6) {
                id.joinItemsSuppliers();
            } else if (ch == 7) {
                id.sumStock();
            } else if (ch == 8) {
                id.minMaxStock();
            } else if (ch == 9) {
                id.groupByCategory();
            } else if (ch == 10) {
                id.orderByPrice();
            } else break;
        }
        x.close();
    }
}
