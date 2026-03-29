
package gestaomood;

import java.time.LocalDate;

public class colecoes {
   public int IdColecoes;
   public String NomeColecoes;
   public String tema;
   public LocalDate datal;
   public String temporada;
   public int idFornecedor;
   
   public colecoes(int IdColecoes, String NomeColecoes, String tema, LocalDate datal, String temporada, int idFornecedor){
       this.IdColecoes = IdColecoes;
       this.NomeColecoes = NomeColecoes;
       this.tema = tema;
       this.datal = datal;
       this.temporada = temporada;
       this.idFornecedor = idFornecedor;
       
   }
}
