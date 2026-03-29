
package gestaomood;


public class fornecedores {
    private int IdFor;
    private String nomeFornecedor;
    private String cnpj;
    private String telefone;
    private String email;
    
    public fornecedores(int IdFor, String nomeFornecedor, String cnpj, String telefone, String email){
        this.IdFor = IdFor;
        this.nomeFornecedor = nomeFornecedor;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.email = email;
    }
}
