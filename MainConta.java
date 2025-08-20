public class MainConta {
    public static void main(String[] args) {
        System.out.println("=== Teste da Classe ContaBancaria ===");
        
        try {
            // Criação de contas
            ContaBancaria contaJoao = new ContaBancaria("Vinicius Fidelis", "123456789", 9000.00);
            ContaBancaria contaMaria = new ContaBancaria("Anna Julia", "987654321", 500.00);
            
            System.out.println("\nContas criadas:");
            System.out.println(contaJoao);
            System.out.println(contaMaria);
            
            // Operações válidas
            System.out.println("\nOperações válidas:");
            contaJoao.depositar(200.50);
            System.out.println("Depósito realizado. Novo saldo João: R$" + contaJoao.getSaldo());
            
            contaJoao.sacar(150.75);
            System.out.println("Saque realizado. Novo saldo João: R$" + contaJoao.getSaldo());
            
            contaJoao.transferir(contaMaria, 300.00);
            System.out.println("\nApós transferência:");
            System.out.println(contaJoao);
            System.out.println(contaMaria);
            
            // Alteração de titular
            contaMaria.setTitular("Maria Oliveira Sousa");
            System.out.println("\nApós mudança de titular:");
            System.out.println(contaMaria);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        // Teste de validações
        System.out.println("\nTestando erros de validação:");
        
        try {
            new ContaBancaria("", "111222333", 1000); // Titular vazio
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar conta: " + e.getMessage());
        }
        
        try {
            ContaBancaria contaInvalida = new ContaBancaria("Teste", "444555666", 200);
            contaInvalida.sacar(300); // Saque maior que saldo
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao sacar: " + e.getMessage());
        }
        
        try {
            ContaBancaria contaInvalida = new ContaBancaria("Teste", "777888999", 200);
            contaInvalida.depositar(-50); // Depósito negativo
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao depositar: " + e.getMessage());
        }
    }
}