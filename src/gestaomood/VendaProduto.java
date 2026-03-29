
package gestaomood;

import java.math.BigDecimal;

public class VendaProduto {
    public int IdVenda;
    public int IdProduto;
    public int quantidade;
    public BigDecimal valorU;

    public VendaProduto(int IdVenda, int IdProduto, int quantidade, BigDecimal valorU) {
        this.IdVenda = IdVenda;
        this.IdProduto = IdProduto;
        this.quantidade = quantidade;
        this.valorU = valorU;
    }
    
    
}
