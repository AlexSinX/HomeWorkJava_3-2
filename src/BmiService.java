public class BmiService {
    public int calculate(double h, double w) {
        return (int)(w / (h * h));
    }
}