# 📊 Sistema de Relatórios PLCS - Template Method Pattern

## 📋 Descrição do Projeto
Sistema de geração de relatórios que utiliza o padrão Template Method para definir uma estrutura consistente de relatórios com cabeçalho, conteúdo e rodapé padronizados.

***

## 🏗️ Estrutura do Projeto

### Classes Principais
1. `Relatorio` (Classe abstrata)
    - Define o template method `exibir`
    - Implementa métodos concretos: `exibirCabecalho()` e `exibirRodape()`
    - Declara o método abstrato: `exibirConteudo()`
2. `RelatorioDeCompras` (Concreta)
    - Gerencia: fornecedores, produtos, valores de compra
    - Calcula saldo total automaticamente
3. `RelatorioDeVendas` (Concreta)
    - Gerencia: compradores, produtos, valores de venda
    - Calcula total de vendas automaticamente

***

## ✨ Funcionalidades

### 📥 Relatório de Compras

- Registro de compras por fornecedor
- Cálculo automático do total gasto
- Listagem detalhada de produtos e valores

### 📤 Relatório de Vendas

- Registro de vendas por cliente
- Cálculo automático do total vendido
- Listagem de produtos vendidos e valores

***

## 🚀 Como Usar

![Exemplo de como usar](img/comoUtilizar.png)

***

## 📊 Exemplo de Saída

![Exemplo de saída](img/exemploSaida.png)

***

## 🔧 Vantagens do Template Method

__✅ Consistência__
- Todos os relatórios seguem o mesmo formato
- Cabeçalho e rodapé padronizados

__✅ Flexibilidade__
- Cada relatório implementa seu conteúdo específico
- Fácil criação de novos tipos de relatório

__✅ Manutenibilidade__
- Alterações no formato afetam todos os relatórios
- Código duplicado eliminado

__✅ Extensibilidade__
- Novos relatórios herdam a estrutura base
- Implementação focada apenas no conteúdo específico

***

## 🛠️ Tecnologias Utilizadas

- __Java ☕__
- __Padrão Template Method 🎨__
- __Programação Orientada a Objetos 🔄__
- __Formatação de saída com printf 🖨️__

***


