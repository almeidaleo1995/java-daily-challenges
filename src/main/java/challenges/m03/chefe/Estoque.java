package challenges.m03.chefe;

import java.math.BigDecimal;
import java.util.*;

public final class Estoque {
  private Map<String, ItemDeEstoque> estoque = new LinkedHashMap<>();

  public void adicionar(ItemDeEstoque item) {

    if (item == null) {
      throw new IllegalArgumentException("O item nao pode ser nulo");
    }

    estoque.merge(
        item.nome(),
        item,
        (itemDeEstoque, itemDeEstoque2) ->
            new ItemDeEstoque(
                item.nome(),
                itemDeEstoque.categoria(),
                itemDeEstoque.quantidade() + itemDeEstoque2.quantidade(),
                itemDeEstoque2.precoUnitario()));
  }

  public void remover(String nome, int quantidade) {
    ItemDeEstoque atual = estoque.get(nome);

    if (atual == null) {
      throw new IllegalArgumentException("Produto não encontrado: " + nome);
    }
    if (quantidade <= 0 || quantidade > atual.quantidade()) {
      throw new IllegalArgumentException("Quantidade inválida para baixa.");
    }

    int novaQuantidade = atual.quantidade() - quantidade;

    if (novaQuantidade == 0) {
      estoque.remove(nome);
    } else {
      estoque.put(
          nome,
          new ItemDeEstoque(
              atual.nome(), atual.categoria(), novaQuantidade, atual.precoUnitario()));
    }
  }

  public int quantidadeDe(String nome) {
    for (Map.Entry<String, ItemDeEstoque> item : estoque.entrySet()) {
      String nomeItemAtual = item.getKey();
      int quantidadeItem = item.getValue().quantidade();
      if (Objects.equals(nomeItemAtual, nome)) {
        return quantidadeItem;
      }
    }
    return 0;
  }

  public BigDecimal valorTotalEmEstoque() {
    BigDecimal total = BigDecimal.ZERO;
    for (ItemDeEstoque itemDeEstoque : estoque.values()) {
      total =
          total.add(
              itemDeEstoque
                  .precoUnitario()
                  .multiply(BigDecimal.valueOf(itemDeEstoque.quantidade())));
    }
    return total;
  }

  public List<String> nomesPorCategoria(Categoria categoria) {

    List<String> nomesPorCategoria = new ArrayList<>();

    for (Map.Entry<String, ItemDeEstoque> item : estoque.entrySet()) {
      String nomeItemAtual = item.getKey();
      Categoria categoriaAtualItem = item.getValue().categoria();
      if (categoriaAtualItem.equals(categoria)) {
        nomesPorCategoria.add(nomeItemAtual);
      }
    }
    return nomesPorCategoria;
  }
}
