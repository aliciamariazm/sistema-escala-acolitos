package escalaacolitos;

import escalaacolitos.view.JanelaPrincipal;
import java.awt.EventQueue;
import javax.swing.UIManager;

/**
 *
 * @author aliciazm
 */
public class Main {

  public static void main(String[] args) {
    try {
      for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
          UIManager.setLookAndFeel(info.getClassName());
          break;
        }
      }
    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
      // segue com a aparência padrão
    }
    EventQueue.invokeLater(() -> new JanelaPrincipal().setVisible(true));
  }
}
