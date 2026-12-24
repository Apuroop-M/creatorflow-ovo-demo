import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * Bounded LIFO Undo Stack for O(1) push/pop state reversion.
 */
public class ActionHistoryStack {
    private final Deque<List<CreatorDeal>> stack = new ArrayDeque<>();
    private final int maxSize;

    public ActionHistoryStack(int maxSize) {
        this.maxSize = maxSize;
    }

    public void push(List<CreatorDeal> snapshot) {
        if (stack.size() >= maxSize) {
            stack.removeLast(); // keep memory bounded
        }
        stack.push(snapshot);
    }

    public List<CreatorDeal> pop() {
        return stack.isEmpty() ? null : stack.pop();
    }

    public List<CreatorDeal> peek() {
        return stack.peek();
    }

    public int size() {
        return stack.size();
    }
}
