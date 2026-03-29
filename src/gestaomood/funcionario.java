
package gestaomood;

import java.time.LocalDate;

public class funcionario {
    public int IdFUN;
    public String NomeFUN;
    public String cargo;
    public LocalDate dataContratacao;
    public String status;
    
    public funcionario(int IdFUN, String NomeFun, String cargo, LocalDate dataContratacao, String status){
        this.IdFUN = IdFUN;
        this.NomeFUN = NomeFun;
        this.cargo = cargo;
        this.dataContratacao = dataContratacao;
        this.status = status;
    }
    
}
