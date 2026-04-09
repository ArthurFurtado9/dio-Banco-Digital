package src.BancoDigital;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta implements IConta {
    
    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
    protected List<Transacao> historico = new ArrayList<>();

    public Conta(Cliente cliente) {
        this.agencia = Conta.AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    @Override
    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do deposito deve ser maior que zero.");
        }
        saldo += valor;
        historico.add(new Transacao("DEPOSITO", valor));
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque de R$ " + valor);
        }
        saldo -= valor;
        historico.add(new Transacao("SAQUE", valor));
    }

    @Override
    public void transferir(double valor, IConta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);
        historico.add(new Transacao("TRANSFERENCIA ENVIADA", valor));
    }

    public void imprimirExtratoDetalhado() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Extrato Detalhado ===\n");
        sb.append(String.format("Titular: %s | Conta: %d\n", this.cliente.getNome(), this.numero));
        sb.append("Movimentacoes:\n");
        
        historico.forEach(t -> sb.append(t.toString()).append("\n"));
        
        sb.append(String.format("Saldo Atual: R$ %.2f\n", this.saldo));
        sb.append("=========================\n");
        
        System.out.println(sb.toString());
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void imprimirInfosComuns() {
        System.out.println(String.format("Titular: %s", this.cliente.getNome()));
        System.out.println(String.format("Agencia: %d", this.agencia));
        System.out.println(String.format("Numero: %d", this.numero));
        System.out.println(String.format("Saldo: %.2f", this.saldo));
    }
}