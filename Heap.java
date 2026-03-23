import java.util.*;

public class Heap {
    static class heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) {
            arr.add(data);

            int x = arr.size() - 1;
            int par = (x - 1) / 2;

            while (arr.get(x) < arr.get(par)) {
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x - 1) / 2;
            }
        }

        public int peek() {
            return arr.get(0);
        }

        public int remove() {
            int data = arr.get(0);

            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);

            arr.remove(arr.size() - 1);

            heapify(0);
            return data;
        }

        private void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minidx = i;

            if (left < arr.size() && arr.get(minidx) > arr.get(left)) {
                minidx = left;
            }

            if (right < arr.size() && arr.get(minidx) > arr.get(right)) {
                minidx = right;
            }

            if (minidx != i) {
                int temp = arr.get(i);
                arr.set(i, arr.get(minidx));
                arr.set(minidx, temp);

                heapify(minidx);
            }
        }

        public void decreaseKey(int index, int newKey) {
            if (index < 0 || index >= arr.size()) {
                throw new IllegalArgumentException("Index out of bounds");
            }
            if (newKey > arr.get(index)) {
                throw new IllegalArgumentException("New key is greater than the current key");
            }

            arr.set(index, newKey);
            // Bubble up the element to maintain the heap property
            while (index > 0 && arr.get(parent(index)) > arr.get(index)) {
                swap(index, parent(index));
                index = parent(index);
            }
        }

        private int parent(int i) {
            return (i - 1) / 2;
        }

        private void swap(int i, int j) {
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }
    }

    public static void main(String args[]) {
        heap pq = new heap();
        pq.add(8);
        pq.add(5);
        pq.add(6);
        pq.add(1);
        pq.add(9);

        // Decrease the key at index 3 from 1 to 2
        pq.decreaseKey(3, 2);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek());
            pq.remove();
        }
    }
}
