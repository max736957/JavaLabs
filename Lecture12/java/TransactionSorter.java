import java.util.Arrays;
import java.util.concurrent.RecursiveAction;

public class TransactionSorter extends RecursiveAction {
    private final Transaction[] data;
    private final int from, to;
    public TransactionSorter(Transaction[] data, int from, int to) {
        this.data = data; this.from = from; this.to = to;
    }
    @Override protected void compute() {
        if (to - from <= 32) {
            Arrays.sort(data, from, to);
            return;
        }
        int mid = (from + to) >>> 1;
        invokeAll(new TransactionSorter(data, from, mid),
                  new TransactionSorter(data, mid, to));
        merge(mid);
    }
    private void merge(int mid) {
        var copy = Arrays.copyOfRange(data, from, to);
        int i = 0, j = mid - from, k = from;
        while (i < mid - from && j < copy.length) {
            data[k++] = copy[i].compareTo(copy[j]) <= 0
                ? copy[i++] : copy[j++];
        }
        while (i < mid - from) data[k++] = copy[i++];
        while (j < copy.length) data[k++] = copy[j++];
    }
}
