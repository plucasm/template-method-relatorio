package negocio;

import java.util.ArrayList;
import java.util.List;

public class RelatorioDeCompras extends Relatorio{

    private List<String> fornecedores;
    private List<String> produtos;
    private List<Float> valorCompra;
    private float saldo;

    public RelatorioDeCompras (){
        this.produtos = new ArrayList<>();
        this.valorCompra = new ArrayList<>();
        this.fornecedores = new ArrayList<>();
        this.saldo = 0;
    }

    @Override
    protected void exibirConteudo() {
        System.out.println("              RELATÓRIO DE COMPRAS");
        System.out.println("           ------------------------\n");

        for(int i=0; i < produtos.size(); i++) {
            saldo += valorCompra.get(i);
            System.out.printf("%d. %s - R$ %.2f - %s\n", i+1, produtos.get(i), valorCompra.get(i),
            fornecedores.get(i));
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("                TOTAL: R$ %.2f\n\n\n", saldo);
    }

    public void comprar(String fornecedor, String produto, Float valor ){
        this.fornecedores.add(fornecedor);
        this.produtos.add(produto);
        this.valorCompra.add(valor);
    }

    public float getSaldo() {return saldo;}
    public void setSaldo(float saldo) {this.saldo = saldo;}
}
