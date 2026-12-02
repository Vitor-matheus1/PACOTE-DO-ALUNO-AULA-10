public class Atividade02 {
    public static void main(String[] args) {
        for (int i = 1; i <= 25; i++) {
            System.out.printf("MONITOR-%03d%n", i);
            if (i % 5 == 0) {
                System.out.println("LOTE CONCLUÍDO");
            }
        }
    }
}
