package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Evento;
import escalaacolitos.service.RegrasEscala;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameTabelaEvento extends javax.swing.JFrame implements UtilFrameCallback {

  private final EventoTableModel tableModel;
  private final ArrayList<Evento> listaEvento;
  private Evento registroEmEdicao;
  private final UtilOperacaoFeita confirmado;

  public FrameTabelaEvento() {
    initComponents();
    this.setLocationRelativeTo(null);
    listaEvento = DaoFactory.getDefaultDaoFactory().getEventoDao().getLista();
    tableModel = new EventoTableModel(listaEvento);
    tableEvento.setModel(tableModel);
    if (!listaEvento.isEmpty()) {
      tableEvento.setRowSelectionInterval(0, 0);
    }
    confirmado = new UtilOperacaoFeita();
  }

  private void initComponents() {
    jPanel1 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    buttonNovo = new javax.swing.JButton("Novo");
    buttonAlterar = new javax.swing.JButton("Alterar");
    buttonExcluir = new javax.swing.JButton("Excluir");
    jScrollPane1 = new javax.swing.JScrollPane();
    tableEvento = new javax.swing.JTable();

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Cadastro de Eventos");

    buttonNovo.addActionListener(this::buttonNovoActionPerformed);
    buttonAlterar.addActionListener(this::buttonAlterarActionPerformed);
    buttonExcluir.addActionListener(this::buttonExcluirActionPerformed);
    jPanel1.add(buttonNovo);
    jPanel1.add(buttonAlterar);
    jPanel1.add(buttonExcluir);


    tableEvento.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    jScrollPane1.setViewportView(tableEvento);

    getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);
    getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
    setSize(700, 400);
  }

  private void buttonNovoActionPerformed(java.awt.event.ActionEvent evt) {
    registroEmEdicao = new Evento(-1);
    FrameRegistroEvento frame = new FrameRegistroEvento(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonAlterarActionPerformed(java.awt.event.ActionEvent evt) {
    if (tableEvento.getSelectedRow() < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaEvento.get(tableEvento.getSelectedRow());
    FrameRegistroEvento frame = new FrameRegistroEvento(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonExcluirActionPerformed(java.awt.event.ActionEvent evt) {
    int posAtual = tableEvento.getSelectedRow();
    if (posAtual < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaEvento.get(posAtual);
      String impedimento = RegrasEscala.verificarExclusao(registroEmEdicao);
      if (impedimento != null) {
        JOptionPane.showMessageDialog(this, impedimento, "Exclusão", JOptionPane.WARNING_MESSAGE);
        return;
      }
    if (JOptionPane.showConfirmDialog(this, "Confirma exclusão do registro selecionado?", "Exclusão",
            JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
      return;
    }
    boolean resultado = DaoFactory.getDefaultDaoFactory().getEventoDao().excluir(registroEmEdicao);
    JOptionPane.showMessageDialog(this,
            (resultado ? "Registro foi excluído." : "Erro ao excluir registro."),
            "Exclusão",
            JOptionPane.WARNING_MESSAGE);
    if (resultado) {
      listaEvento.remove(posAtual);
      tableModel.fireTableDataChanged();
      if (posAtual < listaEvento.size()) {
        tableEvento.setRowSelectionInterval(posAtual, posAtual);
      } else if (!listaEvento.isEmpty()) {
        tableEvento.setRowSelectionInterval(listaEvento.size() - 1, listaEvento.size() - 1);
      }
    }
  }

  private javax.swing.JButton buttonAlterar;
  private javax.swing.JButton buttonExcluir;
  private javax.swing.JButton buttonNovo;
  private javax.swing.JPanel jPanel1;
  private javax.swing.JScrollPane jScrollPane1;
  private javax.swing.JTable tableEvento;

  @Override
  public void runCallback() {
    // Recarrega sempre: se o formulário foi cancelado, desfaz o que ele mudou no registro.
    {
      listaEvento.clear();
      listaEvento.addAll(DaoFactory.getDefaultDaoFactory().getEventoDao().getLista());
      tableModel.fireTableDataChanged();
    }
  }
}
