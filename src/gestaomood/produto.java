
package gestaomood;

import java.math.BigDecimal;

public class produto {
   public int IdProduto;
   public String categoria;
   public String cor;
   public BigDecimal preco;
   public String marca;
   public String SKU;
   public int QuantidadeE;
   public int IdColecao;

    public produto(int IdProduto, String categoria, String cor, BigDecimal preco, String marca, String SKU, int QuantidadeE, int IdColecao) {
        this.IdProduto = IdProduto;
        this.categoria = categoria;
        this.cor = cor;
        this.preco = preco;
        this.marca = marca;
        this.SKU = SKU;
        this.QuantidadeE = QuantidadeE;
        this.IdColecao = IdColecao;
    }
   
}
