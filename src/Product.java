public class Product {
    // ===== Part A - Lesson 1 (Task 3) =====
    // Do NOT write a constructor in Part A.
    // TODO 1: fields - String code, name; double price; int stock; String category
    // TODO 2: void printInfo()          prints exactly: P001 Notebook - 59.5 THB (stock: 20)
    // TODO 3: boolean isInStock()       true when stock > 0
    // TODO 4: void sell(int quantity)   stock -= quantity, only if 0 < quantity <= stock
    // TODO 5: double totalValue()       returns price * stock

    // ===== Part B - Lesson 2 (Task 4) =====
    // TODO 6: Product(String code, String name, double price, int stock, String category)
    //         use this.field = field
    // TODO 7: Product(String code, String name, double price)
    //         stock is 0, category is "General" - call this(...) on the first line
    // TODO 8: Product()
    //         this("P000", "Unnamed", 0.0)

    String code;
    String name;
    double price;
    int stock;
    String category;

    void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    boolean isInStock() {
        return stock > 0;
    }

    void sell(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock = stock - quantity;
        }
    }

    double totalValue() {
        return price * stock;
    }

    Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    Product(String code, String name, double price) {
        this(code, name, price, 0, "General");
    }

    Product() {
        this("P000", "Unnamed", 0.0);
    }
}
