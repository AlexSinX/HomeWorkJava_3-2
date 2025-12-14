public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        int bmi = service.calculate(1.95, 90);

        System.out.println("Индекс массы тела: " + bmi);

    }
}