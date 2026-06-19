package resolucaodatela;

import java.awt.Dimension;
import java.awt.Toolkit;

public class ResolucaoDaTela {
    
    public static void main(String[]args) {
        Dimension tela = Toolkit.getDefaultToolkit().getScreenSize();
        System.out.println("A resolução da tela é: " + tela.width + "x" + tela.height);
    }
}
