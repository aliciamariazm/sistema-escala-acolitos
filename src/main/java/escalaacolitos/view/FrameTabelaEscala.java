package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Escala;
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
public class FrameTabelaEscala extends javax.swing.JFrame implements UtilFrameCallback {

  private final EscalaTableModel tableModel;
  private final ArrayList<Escala> listaEscala;
  private Escala registroEmEdicao;
  private final UtilOperacaoFeita confirmado;

  public FrameTabelaEscala() {
    initComponents();
    this.setLocationRelativeTo(null);
    listaEscala = DaoFactory.getDefaultDaoFactory().getEscalaDao().getLista();
    tableModel = new EscalaTableModel(listaEscala);
    tableEscala.setModel(tableModel);
    if (!listaEscala.isEmpty()) {
      tableEscala.setRowSelectionInterval(0, 0);
    }
    confirmado = new UtilOperacaoFeita();
  }

  private void initComponents() {
    jPanel1 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    buttonNovo = new javax.swing.JButton("Novo");
    buttonAlterar = new javax.swing.JButton("Alterar");
    buttonExcluir = new javax.swing.JButton("Excluir");
    jScrollPane1 = new javax.swing.JScrollPane();
    tableEscala = new javax.swing.JTable();

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Cadastro de Escalas mensais");

    buttonNovo.addActionListener(this::buttonNovoActionPerformed);
    buttonAlterar.addActionListener(this::buttonAlterarActionPerformed);
    buttonExcluir.addActionListener(this::buttonExcluirActionPerformed);
    jPanel1.add(buttonNovo);
    jPanel1.add(buttonAlterar);
    jPanel1.add(buttonExcluir);


    tableEscala.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    jScrollPane1.setViewportView(tableEscala);

    getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);
    getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
    setSize(700, 400);
  }

  private void buttonNovoActionPerformed(java.awt.event.ActionEvent evt) {
    registroEmEdicao = new Escala(-1);
    FrameRegistroEscala frame = new FrameRegistroEscala(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonAlterarActionPerformed(java.awt.event.ActionEvent evt) {
    if (tableEscala.getSelectedRow() < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaEscala.get(tableEscala.getSelectedRow());
    FrameRegistroEscala frame = new FrameRegistroEscala(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonExcluirActionPerformed(java.awt.event.ActionEvent evt) {
    int posAtual = tableEscala.getSelectedRow();
    if (posAtual < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaEscala.get(posAtual);
      String impedimento = RegrasEscala.verificarExclusao(registroEmEdicao);
      if (impedimento != null) {
        JOptionPane.showMessageDialog(this, impedimento, "Exclusão", JOptionPane.WARNING_MESSAGE);
        return;
      }
    if (JOptionPane.showConfirmDialog(this, "Confirma exclusão do registro selecionado?", "Exclusão",
            JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
      return;
    }
    boolean resultado = DaoFactory.getDefaultDaoFactory().getEscalaDao().excluir(registroEmEdicao);
    JOptionPane.showMessageDialog(this,
            (resultado ? "Registro foi excluído." : "Erro ao excluir registro."),
            "Exclusão",
            JOptionPane.WARNING_MESSAGE);
    if (resultado) {
      listaEscala.remove(posAtual);
      tableModel.fireTableDataChanged();
      if (posAtual < listaEscala.size()) {
        tableEscala.setRowSelectionInterval(posAtual, posAtual);
      } else if (!listaEscala.isEmpty()) {
        tableEscala.setRowSelectionInterval(listaEscala.size() - 1, listaEscala.size() - 1);
      }
    }
  }

  private javax.swing.JButton buttonAlterar;
  private javax.swing.JButton buttonExcluir;
  private javax.swing.JButton buttonNovo;
  private javax.swing.JPanel jPanel1;
  private javax.swing.JScrollPane jScrollPane1;
  private javax.swing.JTable tableEscala;

  @Override
  public void runCallback() {
    // Recarrega sempre: se o formulário foi cancelado, desfaz o que ele mudou no registro.
    {
      listaEscala.clear();
      listaEscala.addAll(DaoFactory.getDefaultDaoFactory().getEscalaDao().getLista());
      tableModel.fireTableDataChanged();
    }
  }
}
