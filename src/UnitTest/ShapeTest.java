package UnitTest;

import Shapes.Circle;
import Shapes.Triangle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.*; // BeforeAll, BeforeEach, Test, AfterAll, AfterEach, RepeatedTest, ParameterizedTest
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

class ShapeTest {
    private static int nbTC = 0;
    private static Triangle t;
    private static Circle c;

    // Sai số cho so sánh số thực (float/double)
    private static final double EPS = 1e-4;

    @BeforeAll
    static void beforeClass() {
        System.out.println("Before All");
        t = new Triangle("Triangle");
        c = new Circle("Circle");
    }

    @BeforeEach
    void before() {
        System.out.println("Before TC: " + ++nbTC);
    }

    @Test
    @DisplayName("Kiểm thử cơ bản: Triangle(10,5) & Circle(5)")
    void test() {
        t.setBase(10);
        t.setHeight(5);
        c.setRadius(5);

        System.out.println("The area of " + t.getName() + " : " + t.getArea());
        System.out.println("The area of " + c.getName() + " : " + c.getArea());

        // Triangle: 0.5 * 10 * 5 = 25
        assertEquals(25.0, t.getArea(), EPS);

        // Circle: pi * r^2 = pi * 25
        double expectedCircle = Math.PI * 25;
        assertEquals(expectedCircle, c.getArea(), EPS);
    }

    @RepeatedTest(2)
    @DisplayName("Kiểm thử lặp lại 2 lần")
    void repeatedTest() {
        t.setBase(2);
        t.setHeight(1);
        c.setRadius(5);

        System.out.println("The area of " + t.getName() + " : " + t.getArea());
        System.out.println("The area of " + c.getName() + " : " + c.getArea());

        assertEquals(1.0, t.getArea(), EPS);

        double expectedCircle = Math.PI * 25;
        assertEquals(expectedCircle, c.getArea(), EPS);
    }

    @ParameterizedTest(name = "CSV inline: base={0}, height={1} -> area={2}")
    @CsvSource({
        "2, 10, 10",
        "100, 2, 100",
        "7, 8, 28"
    })
    void testWithCSVSource(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        System.out.println("Triangle area = " + t.getArea());
        assertEquals(area, t.getArea(), EPS);
    }
    @CsvFileSource(resources = "/UnitTest/Vidu_testcases.csv", numLinesToSkip = 1)
    // Nếu bạn để file ở src/UnitTest/Vidu_testcases.csv (non-Maven), có thể dùng:
    // @CsvFileSource(files = "src/UnitTest/Vidu_testcases.csv", numLinesToSkip = 1)
    void testWithCSVFile(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        System.out.println("Triangle area = " + t.getArea());
        assertEquals(area, t.getArea(), EPS);
    }

    @ParameterizedTest(name = "MethodSource: base={0}, height={1} -> area={2}")
    @MethodSource("baseHeightAreaProvider")
    void testWithMethodSource(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        System.out.println("Triangle area = " + t.getArea());
        assertEquals(area, t.getArea(), EPS);
    }

    static Stream<Arguments> baseHeightAreaProvider() {
        return Stream.of(
            Arguments.arguments(10000f, 2f, 10000f),
            Arguments.arguments(9_999_999f, 2f, 9_999_999f)
        );
    }

    @AfterAll
    static void afterClass() {
        System.out.println("Total of TCs: " + nbTC);
        System.out.println("After All");
    }

    @AfterEach
    void after() {
        System.out.println("After TC: " + nbTC);
    }
}

