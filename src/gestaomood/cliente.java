
package gestaomood;

public class cliente {
   private int IdC;
   private String NomeC;
   private String Emailc;
   private String CPF;
   private String telefonec;
   private String Endereco;

    public cliente(int IdC, String NomeC, String Emailc, String CPF, String telefonec, String Endereco) {
        this.IdC = IdC;
        this.NomeC = NomeC;
        this.Emailc = Emailc;
        this.CPF = CPF;
        this.telefonec = telefonec;
        this.Endereco = Endereco;
    }
    
public String getNomeC() {
    return NomeC;
}

public String getEmailc() {
    return Emailc;
}

public String getCPF() {
    return CPF;
}

public String getTelefonec() {
    return telefonec;
}

public String getEndereco() {
    return Endereco;
}
   
}
