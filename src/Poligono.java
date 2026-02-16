import java.util.Scanner;

public class Poligono {
    public static void main(String[] args) throws Exception {
        /*
         * Crea una única función (importante que sólo sea una) que sea capaz
         * de calcular y retornar el área de un polígono.
         * - La función recibirá por parámetro sólo UN polígono a la vez.
         * - Los polígonos soportados serán Triángulo, Cuadrado y Rectángulo.
         * - Imprime el cálculo del área de un polígono de cada tipo.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("¿De qué polígono quieres saber el área? (triangulo, cuadrado, rectangulo): ");
        String poligono = sc.nextLine();
        int areaPoligono = areaPoligono(sc, poligono);

        System.out.printf("El polígono dado es %s y su area es %d", poligono, areaPoligono);

    }

    public static int areaPoligono(Scanner sc, String poligono) {
        int area = 0;
        System.out.println(poligono);
        switch (poligono) {
            case "triangulo":
                System.out.print("Indica la base: ");
                int base = Integer.parseInt(sc.nextLine());
                System.out.print("Indica la altura: ");
                int altura = Integer.parseInt(sc.nextLine());
                area = base * altura / 2;
                break;
            case "rectangulo":
                System.out.print("Indica la base: ");
                int baseR = Integer.parseInt(sc.nextLine());
                System.out.print("Indica la altura: ");
                int alturaR = Integer.parseInt(sc.nextLine());
                area = baseR * alturaR;
                break;
            case "cuadrado":
                System.out.print("Indica la medida de las caras: ");
                int lado = Integer.parseInt(sc.nextLine());
                area = lado * lado;
                break;

            default:
                System.out.println("No se puede calcular.");
                break;
        }
        return area;
    }
}
