import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

public class Main {
    public static void main(String[] args) {
        System.out.print("Digite a quantidade de contribuintes: ");
        Scanner sc = new Scanner(System.in);
        int quantidadeContribuinte = sc.nextInt();

        List<Pessoa> lista = new ArrayList<>();

        for (int i = 1; i <= quantidadeContribuinte; i++) {
            System.out.println("Dados do contribuinte " + i + ":");
            System.out.println("Pessoa física(f) ou jurídica(j)?");
            char tipoPessoa = sc.next().charAt(0);
            sc.nextLine();
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Renda: ");
            double renda = sc.nextDouble();
            if (tipoPessoa == 'f' ) {
                System.out.print("Gastos com saúde: ");
                double gastoSaude = sc.nextDouble();
                lista.add(new PessoaFisica(nome, renda, gastoSaude));
            }
            else {
                System.out.print("Número de funcionários: ");
                int quantidadeFuncionario = sc.nextInt();
                lista.add(new PessoaJuridica(nome, renda, quantidadeFuncionario));
            }
        }

        double soma = 0.0;
        System.out.println();
        System.out.println("Impostos pagos:");
        for (Pessoa pessoaLista : lista){
            System.out.println(pessoaLista.getNome() + ": " + String.format("%.2f", pessoaLista.imposto()));
            soma += pessoaLista.imposto();
        }

        System.out.println();
        System.out.print("Total dos impostos: " + String.format("%.2f", soma));

        sc.close();
    }
}