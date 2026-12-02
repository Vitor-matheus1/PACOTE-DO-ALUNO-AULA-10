public class Desafio {
    public static void main(String[] args) {
        int totalProcessado = 0;
        int numeroLote = 1;

        for (int i = 1; i <= 50; i++) {
            System.out.printf("NOTEBOOK-%03d%n", i);
            totalProcessado++;

            if (i % 10 == 0) {
                System.out.println("LOTE " + numeroLote + " FINALIZADO");
                numeroLote++;
            }
        }

        System.out.println("TOTAL PROCESSADO: " + totalProcessado + " EQUIPAMENTOS");
        System.out.println("PROCESSAMENTO CONCLUÍDO COM SUCESSO");
    }
}
