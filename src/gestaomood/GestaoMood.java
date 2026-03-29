
package gestaomood;

import telas.login;

public class GestaoMood {

    public static void main(String[] args) {
    
        java.awt.EventQueue.invokeLater(() -> {
            new login().setVisible(true);
        });
    }
}
