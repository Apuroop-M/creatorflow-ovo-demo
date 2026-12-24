import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 0-indexed Binary Max-Heap Priority Queue for ranking creator deals.
 * - peek():  O(1)
 * - offer(): O(log n)
 * - poll():  O(log n)
 */
public class DealPriorityQueue {
    private final List<CreatorDeal> heap = new ArrayList<>();

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public CreatorDeal peek() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    public void offer(CreatorDeal deal) {
        heap.add(deal);
        siftUp(heap.size() - 1);
    }

    public CreatorDeal poll() {
        if (heap.isEmpty()) return null;
        CreatorDeal max = heap.get(0);
        CreatorDeal last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return max;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).priorityScore > heap.get(parent).priorityScore) {
                Collections.swap(heap, i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int i) {
        int n = heap.size();
        while (true) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < n && heap.get(left).priorityScore > heap.get(largest).priorityScore) {
                largest = left;
            }
            if (right < n && heap.get(right).priorityScore > heap.get(largest).priorityScore) {
                largest = right;
            }
            if (largest != i) {
                Collections.swap(heap, i, largest);
                i = largest;
            } else {
                break;
            }
        }
    }
}
