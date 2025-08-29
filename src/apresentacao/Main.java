package apresentacao;

import negocio.Relatorio;
import negocio.RelatorioDeCompras;
import negocio.RelatorioDeVendas;

public class Main {
    public static void main(String[] args) {
        RelatorioDeCompras relatorioDeCompras = new RelatorioDeCompras();
        relatorioDeCompras.comprar("Pedro", "Notebook", 3299f);
        relatorioDeCompras.comprar("Pedro", "Mouse", 99f);

        relatorioDeCompras.exibir();

        RelatorioDeVendas relatorioDeVendas = new RelatorioDeVendas();
        relatorioDeVendas.vender("João", "Cadeira Gamer", 899d);
        relatorioDeVendas.vender("Bernardo", "Headset HAVIT", 259d);
        relatorioDeVendas.vender("Julia", "Monitor 24VH", 700d);

        relatorioDeVendas.exibir();

        // Criando relatório de compras
        RelatorioDeCompras compras = new RelatorioDeCompras();
        compras.comprar("Fornecedor A", "Notebook", 3299f);
        compras.comprar("Fornecedor B", "Mouse", 99f);
        compras.exibir();

        // Criando relatório de vendas  
        RelatorioDeVendas vendas = new RelatorioDeVendas();
        vendas.vender("Cliente A", "Cadeira Gamer", 899d);
        vendas.vender("Cliente B", "Headset", 259d);
        vendas.exibir();
    }
}