import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BancoAgenciaMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        Banco banco = new Banco();
        
        System.out.print("Digite o número do banco: ");
        int numeroBanco = scanner.nextInt();
        scanner.nextLine();
        banco.setNumero(numeroBanco);
        
        System.out.print("Digite o nome do banco: ");
        String nomeBanco = scanner.nextLine();
        banco.setNome(nomeBanco);
        
        List<Agencia> agencias = new ArrayList<>();
        
        int quantidadeAgencias = 3; 
        
        System.out.println("\n--- Cadastro de Agências ---");
        for (int i = 1; i <= quantidadeAgencias; i++) {
            System.out.println("\nDados da Agência " + i + ":");
            Agencia agencia = new Agencia();
            
            System.out.print("Digite o número da agência: ");
            int numeroAgencia = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha pendente
            agencia.setNumero(numeroAgencia);
            
            System.out.print("Digite o nome da agência: ");
            String nomeAgencia = scanner.nextLine();
            agencia.setNome(nomeAgencia);
            
            agencias.add(agencia);
        }
        
        banco.setAgencias(agencias);
        
        scanner.close();
        
        System.out.println("Número do Banco: " + banco.getNumero());
        System.out.println("Nome do Banco: " + banco.getNome());
        System.out.println("Agências Cadastradas:");
        for (Agencia agencia : banco.getAgencias()) {
            System.out.println("- Número: " + agencia.getNumero() 
            + ", Nome: " + agencia.getNome());
        }
    }
}