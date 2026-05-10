public class Operadores {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println(a + b); // 13 — soma
        System.out.println(a - b); // 7 — subtração
        System.out.println(a * b); // 30 — multiplicação
        System.out.println(a / b); // 3 — divisão inteira (trunca)
        System.out.println(a % b); // 1 — resto da divisão
        System.out.println(a == b); // false — igualdade
        System.out.println(a != b); // true — diferença
        System.out.println(a > b); // true — maior que
// Operadores lógicos
        boolean ativo = true;
        boolean aprovado = false;
        System.out.println(ativo && aprovado); // false — E (ambos precisam ser true)
        System.out.println(ativo || aprovado); // true — OU (basta um ser true)
        System.out.println(!ativo); // false — NÃO (inverte)
    }
}