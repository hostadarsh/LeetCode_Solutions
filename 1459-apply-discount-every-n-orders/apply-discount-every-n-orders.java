// class Cashier {
//     private final int n, discount;
//     private final Map<Integer, Integer> price = new HashMap<>();
//     private int customers = 0;

//     public Cashier(int n, int discount, int[] products, int[] prices) {
//         this.n = n;
//         this.discount = discount;
//         for (int i = 0; i < products.length; i++) price.put(products[i], prices[i]);
//     }

//     public double getBill(int[] product, int[] amount) {
//         customers++;
//         long bill = 0;  // bill * 100 can be 2 * 10^10, too much for int
//         for (int j = 0; j < product.length; j++) bill += price.get(product[j]) * amount[j];
//         if (customers % n == 0) return bill * (100 - discount) / 100.0;
//         return bill;
//     }
// }


import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>(products.length * 2);
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;

        for (int j = 0; j < product.length; j++) {
            subtotal += (long) amount[j] * priceMap.get(product[j]);
        }

        double total = subtotal;
        if (customerCount % n == 0) {
            total = total * (100.0 - discount) / 100.0;
        }
        return total;
    }
}