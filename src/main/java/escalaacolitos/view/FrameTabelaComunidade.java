package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Comunidade;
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
public class FrameTabelaComunidade extends javax.swing.JFrame implements UtilFrameCallback {

  private final ComunidadeTableModel tableModel;
  private final ArrayList<Comunidade> listaComunidade;
  private Comunidade registroEmEdicao;
  private final UtilOperacaoFeita confirmado;

  public FrameTabelaComunidade() {
    initComponents();
    this.setLocationRelativeTo(null);
    listaComunidade = DaoFactory.getDefaultDaoFactory().getComunidadeDao().getLista();
    tableModel = new ComunidadeTableModel(listaComunidade);
    tableComunidade.setModel(tableModel);
    if (!listaComunidade.isEmpty()) {
      tableComunidade.setRowSelectionInterval(0, 0);
    }
    confirmado = new UtilOperacaoFeita();
  }

  private void initComponents() {
    jPanel1 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    buttonNovo = new javax.swing.JButton("Novo");
    buttonAlterar = new javax.swing.JButton("Alterar");
    buttonExcluir = new javax.swing.JButton("Excluir");
    jScrollPane1 = new javax.swing.JScrollPane();
    tableComunidade = new javax.swing.JTable();

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Cadastro de Comunidades");

    buttonNovo.addActionListener(this::buttonNovoActionPerformed);
    buttonAlterar.addActionListener(this::buttonAlterarActionPerformed);
    buttonExcluir.addActionListener(this::buttonExcluirActionPerformed);
    jPanel1.add(buttonNovo);
    jPanel1.add(buttonAlterar);
    jPanel1.add(buttonExcluir);


    tableComunidade.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    jScrollPane1.setViewportView(tableComunidade);

    getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);
    getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
    setSize(700, 400);
  }

  private void buttonNovoActionPerformed(java.awt.event.ActionEvent evt) {
    registroEmEdicao = new Comunidade(-1);
    FrameRegistroComunidade frame = new FrameRegistroComunidade(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonAlterarActionPerformed(java.awt.event.ActionEvent evt) {
    if (tableComunidade.getSelectedRow() < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaComunidade.get(tableComunidade.getSelectedRow());
    FrameRegistroComunidade frame = new FrameRegistroComunidade(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonExcluirActionPerformed(java.awt.event.ActionEvent evt) {
    int posAtual = tableComunidade.getSelectedRow();
    if (posAtual < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaComunidade.get(posAtual);
      String impedimento = RegrasEscala.verificarExclusao(registroEmEdicao);
      if (impedimento != null) {
        JOptionPane.showMessageDialog(this, impedimento, "Exclusão", JOptionPane.WARNING_MESSAGE);
        return;
      }
    if (JOptionPane.showConfirmDialog(this, "Confirma exclusão do registro selecionado?", "Exclusão",
            JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
      return;
    }
    boolean resultado = DaoFactory.getDefaultDaoFactory().getComunidadeDao().excluir(registroEmEdicao);
    JOptionPane.showMessageDialog(this,
            (resultado ? "Registro foi excluído." : "Erro ao excluir registro."),
            "Exclusão",
            JOptionPane.WARNING_MESSAGE);
    if (resultado) {
      listaComunidade.remove(posAtual);
      tableModel.fireTableDataChanged();
      if (posAtual < listaComunidade.size()) {
        tableComunidade.setRowSelectionInterval(posAtual, posAtual);
      } else if (!listaComunidade.isEmpty()) {
        tableComunidade.setRowSelectionInterval(listaComunidade.size() - 1, listaComunidade.size() - 1);
      }
    }
  }

  private javax.swing.JButton buttonAlterar;
  private javax.swing.JButton buttonExcluir;
  private javax.swing.JButton buttonNovo;
  private javax.swing.JPanel jPanel1;
  private javax.swing.JScrollPane jScrollPane1;
  private javax.swing.JTable tableComunidade;

  @Override
  public void runCallback() {
    // Recarrega sempre: se o formulário foi cancelado, desfaz o que ele mudou no registro.
    {
      listaComunidade.clear();
      listaComunidade.addAll(DaoFactory.getDefaultDaoFactory().getComunidadeDao().getLista());
      tableModel.fireTableDataChanged();
    }
  }
}
