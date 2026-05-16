import java.util.HashMap;
import java.util.Map;

public class PolynomialApp {
    public static void main(String[] args) {
        HashMap<Integer, Float> poly1 = new HashMap<>();
        poly1.put(2, 5.0f);
        poly1.put(1, 3.5f);
        poly1.put(0, 2.0f);

        HashMap<Integer, Float> poly2 = new HashMap<>();
        poly2.put(3, 1.0f);
        poly2.put(2, 2.0f);
        poly2.put(0, 4.0f);

        HashMap<Integer, Float> result = new HashMap<>();

        result.putAll(poly1);

        for (Map.Entry<Integer, Float> entry : poly2.entrySet()) {
            Integer power = entry.getKey();
            Float coefficient = entry.getValue(); 

            if (result.containsKey(power)) {
                result.put(power, result.get(power) + coefficient);
            } else {
                result.put(power, coefficient);
            }
        }

        System.out.println("Poly 1: " + poly1);
        System.out.println("Poly 2: " + poly2);
        System.out.println("Sum: " + result);
    }
}