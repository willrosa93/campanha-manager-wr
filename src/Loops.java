public class Loops {
    public static void main(String[] args) {
// for: quando você sabe quantas vezes repetir
// int i = 0 → começa em 0; i < 3 → continua enquanto i for menor que 3; i++ → incrementa
        for (int i = 0; i < 3; i++) {
            System.out.println("Dia " + (i + 1));
        }
// while: quando não sabe quantas vezes, mas tem uma condição
        int budget = 1000;
        while (budget > 0) {
            System.out.println("Budget restante: " + budget);
            budget -= 300; // equivale a: budget = budget - 300
        }
// for-each: percorre cada elemento de uma lista/array
        String[] campanhas = {"Nike", "Coca-Cola", "Globo"};
        for (String c : campanhas) { // "para cada String c em campanhas"
            System.out.println("Campanha: " + c);
        }
    }
}