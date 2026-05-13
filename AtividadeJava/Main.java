package AtividadeJava;

public class Main {
    public static void main(String[] args){

        ContaCorrente cc = new ContaCorrente("Lucas", 1000, Status.ATIVA, 2000);
        ContaPoupança cp = new ContaPoupança("João", 0, Status.ENCERRADA, 600);
        ContaEmpresarial ce = new ContaEmpresarial("Sandro", 5000, Status.ATIVA,
                "12.345.678/0001-90", 20000, "Santos Corporation LTDA");

        System.out.println("------ DADOS INICIAIS -------");
        System.out.println(cc.toString());
        System.out.println(ce.toString());
        System.out.println(cp.toString());

        System.out.println("\n------ DEPÓSITOS E SAQUES -------");
        cc.depositar(500); // Testando depósito
        ce.sacar(200);     // Testando saque com juros da conta empresarial

        System.out.println("\n------ TRANSFERÊNCIA (DESAFIO) -------");
        cc.transferir(ce, 300);

        System.out.println("\n------ PAGAMENTOS (DESAFIO) -------");

        cc.processarPagamento(150, "Boleto");
        ce.processarPagamento(6000, "Pix"); // Vai falhar pelo limite de R$ 5.000,00 do Pix
        ce.processarPagamento(4000, "Pix"); // Vai dar certo

        System.out.println("\n------ SALDOS FINAIS -------");
        System.out.println(cc.toString());
        System.out.println(ce.toString());
    }
}