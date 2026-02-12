import java.util.Scanner;

public class Lab3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("13-тапсырма: Екі нүктенің арақашықтығы");
        task13(sc);

        System.out.println("\n14-тапсырма: Тік бұрышты үшбұрыш гипотенуза және аудан");
        task14(sc);

        System.out.println("\n15-тапсырма: Екі санның қосындысы, айырмасы, көбейтіндісі");
        task15(sc);

        System.out.println("\n16-тапсырма: Тең қабырғалы үшбұрыш ауданы");
        task16(sc);

        System.out.println("\n17-тапсырма: Тік бұрышты үшбұрыш, екінші катет және ішкі шеңбер ауданы");
        task17(sc);

        System.out.println("\n18-тапсырма: Үшбұрышқа қатысты биіктік, медиана, биссектриса және шеңберлер");
        task18(sc);
    }

    // 13. Екі нүктенің арақашықтығы
    static void task13(Scanner sc) {
        System.out.print("x1 = "); double x1 = sc.nextDouble();
        System.out.print("y1 = "); double y1 = sc.nextDouble();
        System.out.print("x2 = "); double x2 = sc.nextDouble();
        System.out.print("y2 = "); double y2 = sc.nextDouble();

        double d = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("Арақашықтық = " + d);
    }

    // 14. Тік бұрышты үшбұрыш гипотенуза және ауданы
    static void task14(Scanner sc) {
        System.out.print("Катет a = "); double a = sc.nextDouble();
        System.out.print("Катет b = "); double b = sc.nextDouble();

        double c = Math.sqrt(a*a + b*b); // гипотенуза
        double area = (a*b)/2; // аудан
        System.out.println("Гипотенуза = " + c);
        System.out.println("Аудан = " + area);
    }

    // 15. Қосынды, айырма, көбейтінді
    static void task15(Scanner sc) {
        System.out.print("a = "); double a = sc.nextDouble();
        System.out.print("b = "); double b = sc.nextDouble();

        System.out.println("Қосынды = " + (a+b));
        System.out.println("Айырма = " + (a-b));
        System.out.println("Көбейтінді = " + (a*b));
    }

    // 16. Тең қабырғалы үшбұрыш ауданы
    static void task16(Scanner sc) {
        System.out.print("Қабырға a = "); double a = sc.nextDouble();
        double area = (Math.sqrt(3)/4) * a * a;
        System.out.println("Үшбұрыш ауданы = " + area);
    }

    // 17. Тік бұрышты үшбұрыш, екінші катет және ішкі шеңбер ауданы
    static void task17(Scanner sc) {
        System.out.print("Гипотенуза c = "); double c = sc.nextDouble();
        System.out.print("Бір катет a = "); double a = sc.nextDouble();

        double b = Math.sqrt(c*c - a*a); // екінші катет
        double s = (a+b+c)/2; // жарты периметр
        double inCircleArea = Math.sqrt((s*(s-a)*(s-b)*(s-c))); // Герон формуласы арқылы
        System.out.println("Екінші катет b = " + b);
        System.out.println("Ішкі шеңбер ауданы = " + inCircleArea);
    }

    // 18. Үшбұрышқа қатысты биіктік, медиана, биссектриса, шеңберлер
    static void task18(Scanner sc) {
        System.out.print("Қабырғалар a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double s = (a+b+c)/2; // жарты периметр
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c)); // Герон формуласы

        // Биіктік h_a
        double h_a = 2*area/a;

        // Медиана m_a
        double m_a = 0.5*Math.sqrt(2*b*b + 2*c*c - a*a);

        // Биссектриса l_a
        double l_a = 2*Math.sqrt(b*c*s*(s-a))/(b+c);

        // Ішкі шеңбер радиусы r, сыртқы шеңбер радиусы R
        double r = area / s;
        double R = (a*b*c)/(4*area);

        System.out.println("Биіктік (h_a) = " + h_a);
        System.out.println("Медиана (m_a) = " + m_a);
        System.out.println("Биссектриса (l_a) = " + l_a);
        System.out.println("Ішкі шеңбер радиусы (r) = " + r);
        System.out.println("Сыртқы шеңбер радиусы (R) = " + R);
    }
}
