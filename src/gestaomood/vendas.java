
package gestaomood;

import java.math.BigDecimal;
import java.time.LocalDate;

public class vendas {
    public int IdV;
    public LocalDate dataV;
    public BigDecimal ValorT;
    public String pagamento;
    public int IdCliente;
    public int IdFuncionario;

    public vendas(int IdV, LocalDate dataV, BigDecimal ValorT, String pagamento, int IdCliente, int IdFuncionario) {
        this.IdV = IdV;
        this.dataV = dataV;
        this.ValorT = ValorT;
        this.pagamento = pagamento;
        this.IdCliente = IdCliente;
        this.IdFuncionario = IdFuncionario;
    }
    

    public LocalDate getDataV() {
        return dataV;
    }

    public BigDecimal getValorT() {
        return ValorT;
    }

    public String getPagamento() {
        return pagamento;
    }

    public int getIdCliente() {
        return IdCliente;
    }

    public int getIdFuncionario() {
        return IdFuncionario;
    }
}

