import java.util.ArrayList;
import java.util.List;

public class Collections {
    public static void main(String[] args) {
        List<String> campanhas = new ArrayList<>();
        campanhas.add("Nike");
        campanhas.add("Coca-Cola");
        campanhas.add("Bradesco");

        System.out.println(campanhas.size());            // 3
        System.out.println(campanhas.get(0));            // Nike
        System.out.println(campanhas.contains("Nike"));  // true
        campanhas.remove("Coca-Cola");

        for (String c : campanhas) System.out.println(c);
    }
}