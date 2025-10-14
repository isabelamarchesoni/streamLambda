package br.edu.fatecpg.tecprog.lojaprodutos.view;
import br.edu.fatecpg.tecprog.lojaprodutos.model.Produto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("Notebook", "eletronicos", 3000));
        produtos.add(new Produto("Laptop", "eletronicos", 1500));
        produtos.add(new Produto("Fone", "eletronicos", 1000));
        produtos.add(new Produto("Jaqueta", "roupas", 200));
        produtos.add(new Produto("Calça", "roupas", 300));
        produtos.add(new Produto("Pijama", "roupas", 100));

        //Filtrar produtos da categoria eletronicos
        List<Produto> categoriaEletronico = produtos.stream()
                .filter(p -> p.getCategoria().contains("eletronicos"))
                .toList();
        System.out.println("Produtos da categoria Eletronicos");
        categoriaEletronico.forEach(System.out::println);

        //Aplicar um desconto de 10% nos produtos eletronicos e ordenar por preço crescente
        List<Produto> descontoEletronicos = categoriaEletronico.stream()
                .map(produto -> {
                    Produto produtoAtualizado = new Produto(
                            produto.getNome(),
                            produto.getCategoria(),
                            produto.getPreco() * 0.9  // aplica 10% de desconto
                    );
                    return produtoAtualizado;
                })
                .sorted(Comparator.comparing(Produto::getPreco))
                .toList();
        System.out.println("Produtos da categoria Eletronicos com desconto:");
        descontoEletronicos.forEach(System.out::println);

        //Calcular total de gastos em produtos da categoria "Roupas" usando reduce
        Double calcularGastos = produtos.stream()
                .filter(p -> p.getCategoria().contains("roupas"))
                .map(p -> p.getPreco())
                .reduce(0.0, Double::sum);
        System.out.println("Gastos totais em produtos da categoria Roupas: ");
        System.out.println(calcularGastos);

        //Agrupar produtos por categoria e calcular a media de preço de cada grupo
        Map<String, Double> mediaCategoria = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::getCategoria,
                        Collectors.averagingDouble(Produto::getPreco)
                ));
        System.out.println("Media de preço por categoria:");
        mediaCategoria.forEach((categoria, media) -> {
            System.out.println(categoria + ":");
            System.out.printf("%.2f%n", media);
        });
    }
}


