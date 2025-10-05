import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class BigRectLister {
    public static void main(String[] args) {
        Filter filter = new BigRectangleFilter();

        // Build 10 rectangles with a mix of perimeters (some <=10, some >10)
        List<Rectangle> rects = new ArrayList<>();
        rects.add(new Rectangle(1, 1)); // P=4
        rects.add(new Rectangle(1, 4)); // P=10
        rects.add(new Rectangle(2, 3)); // P=10
        rects.add(new Rectangle(2, 4)); // P=12 BIG
        rects.add(new Rectangle(3, 3)); // P=12 BIG
        rects.add(new Rectangle(5, 1)); // P=12 BIG
        rects.add(new Rectangle(4, 2)); // P=12 BIG
        rects.add(new Rectangle(6, 1)); // P=14 BIG
        rects.add(new Rectangle(2, 2)); // P=8
        rects.add(new Rectangle(3, 1)); // P=8

        System.out.println("All rectangles and whether they are BIG (perimeter > 10):\n");
        for (Rectangle r : rects) {
            int perimeter = 2 * (r.width + r.height);
            boolean isBig = filter.accept(r);
            System.out.printf("%-35s perimeter=%-3d  %s%n",
                    r.toString(), perimeter, isBig ? "BIG" : "small");
        }

        System.out.println("\nRectangles with big perimeters (>10):");
        rects.stream()
                .filter(filter::accept)
                .forEach(r -> System.out.println(r + " perimeter=" + (2 * (r.width + r.height))));
    }
}
