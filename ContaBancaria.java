public class ContaBancaria {
    private String titular;
    private String numero;
    private double saldo;

    public ContaBancaria(String titular, String numero, double saldoInicial) {
        validarTitular(titular);
        validarNumero(numero);
        validarSaldoInicial(saldoInicial);
        
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        validarValorPositivo(valor, "depósito");
        this.saldo += valor;
    }

    public void sacar(double valor) {
        validarValorPositivo(valor, "saque");
        validarSaldoSuficiente(valor);
        this.saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            throw new IllegalArgumentException("Conta de destino não pode ser nula");
        }
        this.sacar(valor); // Validações ocorrem aqui
        destino.depositar(valor);
    }

    // Métodos de acesso
    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String novoTitular) {
        validarTitular(novoTitular);
        this.titular = novoTitular;
    }

    // Métodos auxiliares de validação
    private void validarTitular(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular deve ser informado");
        }
    }

    private void validarNumero(String numeroConta) {
        if (numeroConta == null || numeroConta.trim().isEmpty()) {
            throw new IllegalArgumentException("Número da conta deve ser informado");
        }
    }

    private void validarSaldoInicial(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }
    }

    private void validarValorPositivo(double valor, String operacao) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor para " + operacao + " deve ser positivo");
        }
    }

    private void validarSaldoSuficiente(double valor) {
        if (valor > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para esta operação");
        }
    }

    @Override
    public String toString() {
        String numeroMascarado = "***" + this.numero.substring(Math.max(0, this.numero.length() - 4));
        return String.format("Conta %s | Titular: %s | Saldo: R$ %.2f", 
               numeroMascarado, this.titular, this.saldo);
    }
}
