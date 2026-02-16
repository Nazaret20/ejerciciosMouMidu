import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

public class PoligonoTest {

    @Test
    public void testAreaTriangulo() {
        // Triangle with base=10, height=5 -> area = 10*5/2 = 25
        String input = "10\n5\n";
        Scanner sc = new Scanner(input);
        int area = Poligono.areaPoligono(sc, "triangulo");
        assertEquals(25, area, "Triangle area should be base * height / 2");
    }

    @Test
    public void testAreaRectangulo() {
        // Rectangle with base=8, height=4 -> area = 8*4 = 32
        String input = "8\n4\n";
        Scanner sc = new Scanner(input);
        int area = Poligono.areaPoligono(sc, "rectangulo");
        assertEquals(32, area, "Rectangle area should be base * height");
    }

    @Test
    public void testAreaCuadrado() {
        // Square with side=6 -> area = 6*6 = 36
        String input = "6\n";
        Scanner sc = new Scanner(input);
        int area = Poligono.areaPoligono(sc, "cuadrado");
        assertEquals(36, area, "Square area should be side * side");
    }

    @Test
    public void testInvalidPolygonType() {
        // Invalid polygon type should return 0
        String input = "";
        Scanner sc = new Scanner(input);
        int area = Poligono.areaPoligono(sc, "pentagono");
        assertEquals(0, area, "Invalid polygon type should return 0");
    }
}
