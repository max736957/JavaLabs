import java.lang.foreign.*;
public class MemoryDemo {
    public static void main(String[] args) {
        try (var arena = Arena.ofConfined()) {
            SegmentAllocator allocator = arena;
            MemorySegment segment = allocator.allocate(1024);
            segment.fill((byte) 0);
            System.out.println("Size: " + segment.byteSize());
            System.out.println("First byte: " + segment.get(ValueLayout.JAVA_BYTE, 0));
        }
    }
}
