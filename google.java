import java.util.*;

public class google {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number of items and the number of items to deliver
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] c = new int[n];
        int[] d = new int[n];

        // Read the prices and delivery costs
        for (int i = 0; i < n; i++) {
            c[i] = scanner.nextInt();
        }
        for (int i = 0; i < n; i++) {
            d[i] = scanner.nextInt();
        }

        // Array to store profit potential of items
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(c[i], d[i]);
        }

        // Sort items by price in descending order
        Arrays.sort(items, Comparator.comparingInt((Item item) -> item.price).reversed());

        // Use a priority queue to keep track of the minimum delivery cost among the selected items
       

        // Select the top m items with the highest prices
        int totalPrice = 0;
       int i=0,j=m-1;
       while(j<n){
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int p=0;
        for(int k=i;k<=j;k++){
            minHeap.add(items[k].deliveryCost);
            p+=items[k].price;
        }
        int dc=minHeap.peek();
        p+=dc*m;
        if(p>totalPrice)
        totalPrice=p;

        i++;
        j++;

       }

        // Output the result
        System.out.println(totalPrice);
    }

    // Class to store item details
    static class Item  {
        int price; // price
        int deliveryCost; // delivery cost

        Item(int price, int deliveryCost) {
            this.price = price;
            this.deliveryCost = deliveryCost;
        }
        
    }
}
