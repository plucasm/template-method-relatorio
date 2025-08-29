package negocio;

public abstract class Relatorio {
    public final void exibir(){
        this.exibirCabecalho();
        this.exibirConteudo();
        this.exibirRodape();
    }

    private void exibirCabecalho() {
        System.out.println("             PLCS SYSTEM RELATÓRIOS\n");
    }
    
    protected abstract void exibirConteudo();

    private void exibirRodape() {
        System.out.println("Av. Major Carlos Pinto, 5x4 - Rio Grande / RS\nRedes: @PlcsSytem       Contato: (53) 984x5-x67x\n\n--------------------------------------------------");
    }
}
