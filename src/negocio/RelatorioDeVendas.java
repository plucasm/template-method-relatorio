package negocio;

import java.util.ArrayList;
import java.util.List;

public class RelatorioDeVendas extends Relatorio {

    private List<String> compradores;
    private List<String> produtos;
    private List<Double> valorVendas;
    private double total;

    public RelatorioDeVendas(){
        this.compradores = new ArrayList<>();
        this.produtos = new ArrayList<>();
        this.valorVendas = new ArrayList<>();
        this.total = 0;
    }
    
    @Override
    protected void exibirConteudo() {
        System.out.println("              RELATÓRIO DE VENDAS   ");
        System.out.println("           ------------------------\n");

        for(int i=0; i < produtos.size(); i++){
            total += valorVendas.get(i);
            System.out.printf("%d. %s R$ %.2f - Comprador: %s\n", i+1, produtos.get(i), valorVendas.get(i), compradores.get(i));
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("                TOTAL: %.2f\n\n", total);
    }

    public void vender(String comprador, String produto, Double valor) {
        this.compradores.add(comprador);
        this.produtos.add(produto);
        this.valorVendas.add(valor);
    }
}
