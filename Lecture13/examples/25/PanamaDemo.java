import java.lang.foreign.*;
public class PanamaDemo {
    public static void main(String[] args) {
        try (var arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(100);
            long address = segment.address();
            System.out.println("Size: " + segment.byteSize());
            System.out.println("Address: " + address);
        }
    }
}
