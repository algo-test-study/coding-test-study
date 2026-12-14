import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        FastInput input = new FastInput();
        int size = input.nextInt();
        int[] heap = new int[size];

        for (int index = 0; index < size; index++) {
            heap[index] = input.nextInt();
        }
        for (int index = size / 2 - 1; index >= 0; index--) {
            siftDown(heap, index);
        }

        int total = size * size;
        for (int index = size; index < total; index++) {
            int value = input.nextInt();
            if (value > heap[0]) {
                heap[0] = value;
                siftDown(heap, 0);
            }
        }

        System.out.println(heap[0]);
    }

    private static void siftDown(int[] heap, int index) {
        int value = heap[index];
        while (index < heap.length / 2) {
            int child = index * 2 + 1;
            int right = child + 1;
            if (right < heap.length && heap[right] < heap[child]) {
                child = right;
            }
            if (value <= heap[child]) {
                break;
            }

            heap[index] = heap[child];
            index = child;
        }
        heap[index] = value;
    }

    private static class FastInput {
        private final byte[] buffer = new byte[1 << 16];
        private int position;
        private int length;

        private int nextInt() throws IOException {
            int current = read();
            while (current != -1 && current <= ' ') {
                current = read();
            }

            boolean negative = current == '-';
            if (negative) {
                current = read();
            }

            int value = 0;
            while (current >= '0' && current <= '9') {
                value = value * 10 + current - '0';
                current = read();
            }
            if (negative) {
                return -value;
            }
            return value;
        }

        private int read() throws IOException {
            if (position >= length) {
                length = System.in.read(buffer);
                position = 0;
                if (length < 0) {
                    return -1;
                }
            }
            return buffer[position++];
        }
    }
}
