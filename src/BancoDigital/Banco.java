package src.BancoDigital;

import java.util.HashMap;
import java.util.Map;

public class Banco {
    private String nome;
    private Map<Integer, Conta> contas = new HashMap<>(); 

    public Banco(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta conta) {
        this.contas.put(conta.getNumero(), conta);
    }

    public Conta buscarContaPorNumero(int numero) {
        return contas.get(numero);
    }

    public void listarContas() {
        System.out.println("=== Contas do Banco " + this.nome + " ===");
        contas.values().forEach(conta -> 
            System.out.println("Conta: " + conta.getNumero() + " | Titular: " + conta.cliente.getNome())
        );
    }
}