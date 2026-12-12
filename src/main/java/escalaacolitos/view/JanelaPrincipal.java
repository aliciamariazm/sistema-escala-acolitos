package escalaacolitos.view;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

/**
 * Janela do sistema, com uma aba por cadastro. Ao trocar de aba, os dados
 * são relidos, para que um cadastro feito em outra aba já apareça.
 *
 * @author aliciazm
 */
public class JanelaPrincipal extends JFrame {

  public JanelaPrincipal() {
    super("Sistema de Escala de Acólitos");
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    JTabbedPane abas = new JTabbedPane();
    abas.addTab("Escala", new PainelItemEscala());
    abas.addTab("Eventos", new PainelEvento());
    abas.addTab("Acólitos", new PainelAcolito());
    abas.addTab("Comunidades", new PainelComunidade());
    abas.addTab("Escalas mensais", new PainelEscala());
    abas.addChangeListener(e -> {
      if (abas.getSelectedComponent() instanceof PainelCadastro<?> painel) {
        painel.atualizar();
      }
    });

    add(abas);
    setMinimumSize(new Dimension(760, 420));
    setSize(new Dimension(900, 520));
    setLocationRelativeTo(null);
  }
}
