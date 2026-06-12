import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class compras {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<ListaCompra> listas = new ArrayList<>();

    static class Item {
        String descricao;
        String unidade;
        double quantidade;

        Item(String descricao, String unidade, double quantidade) {
            this.descricao = descricao;
            this.unidade = unidade;
            this.quantidade = quantidade;
        }
    }

    static class CompraItem {
        Item item;
        double preco;
        double quantidadeComprada;

        CompraItem(Item item, double preco, double quantidadeComprada) {
            this.item = item;
            this.preco = preco;
            this.quantidadeComprada = quantidadeComprada;
        }

        double getTotal() {
            return preco * quantidadeComprada;
        }
    }

    static class ListaCompra {
        String nome;
        ArrayList<Item> itens = new ArrayList<>();
        ArrayList<CompraItem> compras = new ArrayList<>();

        ListaCompra(String nome) {
            this.nome = nome;
        }
    }

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("""
            .-------------------.
            | Gestão de compras |
            '-------------------'
            Selecione a opção:
            1. Nova lista
            2. Fazer compras
            3. Relatório
            0. Sair
            """);

            System.out.print(">> Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1:
                    novaLista();
                    break;
                case 2:
                    fazerCompras();
                    break;
                case 3:
                    relatorio();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void novaLista() {

        String nomePadrao = "lista_" +
                LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        System.out.print(">> Nova lista, informe o nome [" + nomePadrao + "]: ");
        String nome = sc.nextLine();

        if (nome.isBlank()) {
            nome = nomePadrao;
        }

        ListaCompra lista = new ListaCompra(nome);

        while (true) {

            System.out.println(">> ---Informe o item---------");

            System.out.print(">> Descrição: ");
            String descricao = sc.nextLine();

            if (descricao.isBlank()) {
                break;
            }

            System.out.print(">> Unidade (UN, KG, LT, CX): ");
            String unidade = sc.nextLine().toUpperCase();

            System.out.print(">> Quantidade: ");
            double quantidade = Double.parseDouble(sc.nextLine());

            lista.itens.add(new Item(descricao, unidade, quantidade));
        }

        listas.add(lista);

        System.out.println(">> ---Lista salva!---------");
    }

    public static void fazerCompras() {

        ListaCompra lista = selecionarLista();

        if (lista == null) {
            return;
        }

        System.out.println("\n>> ---Fazer compras [" + lista.nome + "]---");

        for (int i = 0; i < lista.itens.size(); i++) {

            Item item = lista.itens.get(i);

            System.out.println("(" + (i + 1) + "/" + lista.itens.size() + ") Produto "
                    + item.descricao + " "
                    + item.quantidade + " "
                    + item.unidade);

            System.out.print("Quantidade [" + item.quantidade + " " + item.unidade + "]: ");
            String qtd = sc.nextLine();

            double quantidadeCompra;

            if (qtd.isBlank()) {
                quantidadeCompra = item.quantidade;
            } else {
                quantidadeCompra = Double.parseDouble(qtd);
            }

            System.out.print("Preço: ");
            double preco = Double.parseDouble(sc.nextLine());

            if (preco == 0) {
                continue;
            }

            lista.compras.add(
                    new CompraItem(item, preco, quantidadeCompra)
            );
        }

        double total = 0;

        for (CompraItem compra : lista.compras) {
            total += compra.getTotal();
        }

        System.out.println("\n>> ---Total------------------");
        System.out.printf(">> R$: %.2f%n", total);
    }

    public static void relatorio() {

        ListaCompra lista = selecionarLista();

        if (lista == null) {
            return;
        }

        System.out.println("\n>> ---Relatório [" + lista.nome + "]---");
        System.out.println("Item, Descrição, Qtd, UN, Preço");

        double total = 0;

        for (int i = 0; i < lista.compras.size(); i++) {

            CompraItem compra = lista.compras.get(i);

            System.out.printf("%d, %s, %.2f, %s, %.2f%n",
                    i + 1,
                    compra.item.descricao,
                    compra.quantidadeComprada,
                    compra.item.unidade,
                    compra.preco);

            total += compra.getTotal();
        }

        System.out.printf("0, TOTAL, -, -, %.2f%n", total);
    }

    public static ListaCompra selecionarLista() {

        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada.");
            return null;
        }

        System.out.println("\nListas disponíveis:");

        for (int i = 0; i < listas.size(); i++) {
            System.out.println((i + 1) + " - " + listas.get(i).nome);
        }

        System.out.print("Escolha: ");
        int opcao = Integer.parseInt(sc.nextLine());

        return listas.get(opcao - 1);
    }
}