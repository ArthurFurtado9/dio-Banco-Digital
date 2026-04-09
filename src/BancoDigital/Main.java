package src.BancoDigital;

public class Main {
    public static void main(String[] args) {
        Banco meuBanco = new Banco("DevBank");

        Cliente arthur = new Cliente();
        arthur.setNome("Arthur Furtado");
        
        Conta cc = new ContaCorrente(arthur);
        Conta poupanca = new ContaPoupanca(arthur);

        meuBanco.adicionarConta(cc);
        meuBanco.adicionarConta(poupanca);

        cc.depositar(500);
        cc.sacar(100);
        cc.transferir(150, poupanca);
        
        try {
            cc.sacar(1000); 
        } catch (SaldoInsuficienteException e) {
            System.out.println("Bloqueio de Seguranca: " + e.getMessage());
        }

        System.out.println("\n");
        cc.imprimirExtratoDetalhado();
        
        System.out.println("\n");
        meuBanco.listarContas();
    }
}
