package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.ItemEscala;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameTabelaItemEscala extends javax.swing.JFrame implements UtilFrameCallback {

  private final ItemEscalaTableModel tableModel;
  private final ArrayList<ItemEscala> listaItemEscala;
  private ItemEscala registroEmEdicao;
  private final UtilOperacaoFeita confirmado;

  public FrameTabelaItemEscala() {
    initComponents();
    this.setLocationRelativeTo(null);
    listaItemEscala = DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista();
    tableModel = new ItemEscalaTableModel(listaItemEscala);
    tableItemEscala.setModel(tableModel);
    if (!listaItemEscala.isEmpty()) {
      tableItemEscala.setRowSelectionInterval(0, 0);
    }
    confirmado = new UtilOperacaoFeita();
  }

  private void initComponents() {
    jPanel1 = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    buttonNovo = new javax.swing.JButton("Novo");
    buttonAlterar = new javax.swing.JButton("Alterar");
    buttonExcluir = new javax.swing.JButton("Excluir");
    jScrollPane1 = new javax.swing.JScrollPane();
    tableItemEscala = new javax.swing.JTable();

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setTitle("Escala de Acólitos");

    buttonNovo.addActionListener(this::buttonNovoActionPerformed);
    buttonAlterar.addActionListener(this::buttonAlterarActionPerformed);
    buttonExcluir.addActionListener(this::buttonExcluirActionPerformed);
    jPanel1.add(buttonNovo);
    jPanel1.add(buttonAlterar);
    jPanel1.add(buttonExcluir);

    jPanel1.add(javax.swing.Box.createHorizontalStrut(30));
    buttonCadEvento = new javax.swing.JButton("Cad. eventos");
    buttonCadEvento.addActionListener(evt -> new FrameTabelaEvento().setVisible(true));
    jPanel1.add(buttonCadEvento);
    buttonCadAcolito = new javax.swing.JButton("Cad. acólitos");
    buttonCadAcolito.addActionListener(evt -> new FrameTabelaAcolito().setVisible(true));
    jPanel1.add(buttonCadAcolito);
    buttonCadComunidade = new javax.swing.JButton("Cad. comunidades");
    buttonCadComunidade.addActionListener(evt -> new FrameTabelaComunidade().setVisible(true));
    jPanel1.add(buttonCadComunidade);
    buttonCadEscala = new javax.swing.JButton("Cad. escalas");
    buttonCadEscala.addActionListener(evt -> new FrameTabelaEscala().setVisible(true));
    jPanel1.add(buttonCadEscala);

    tableItemEscala.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    jScrollPane1.setViewportView(tableItemEscala);

    getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);
    getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
    setSize(1000, 480);
  }

  private void buttonNovoActionPerformed(java.awt.event.ActionEvent evt) {
    registroEmEdicao = new ItemEscala(-1);
    FrameRegistroItemEscala frame = new FrameRegistroItemEscala(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonAlterarActionPerformed(java.awt.event.ActionEvent evt) {
    if (tableItemEscala.getSelectedRow() < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaItemEscala.get(tableItemEscala.getSelectedRow());
    FrameRegistroItemEscala frame = new FrameRegistroItemEscala(registroEmEdicao, confirmado, this);
    frame.setVisible(true);
  }

  private void buttonExcluirActionPerformed(java.awt.event.ActionEvent evt) {
    int posAtual = tableItemEscala.getSelectedRow();
    if (posAtual < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return;
    }
    registroEmEdicao = listaItemEscala.get(posAtual);
    if (JOptionPane.showConfirmDialog(this, "Confirma exclusão do registro selecionado?", "Exclusão",
            JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
      return;
    }
    boolean resultado = DaoFactory.getDefaultDaoFactory().getItemEscalaDao().excluir(registroEmEdicao);
    JOptionPane.showMessageDialog(this,
            (resultado ? "Registro foi excluído." : "Erro ao excluir registro."),
            "Exclusão",
            JOptionPane.WARNING_MESSAGE);
    if (resultado) {
      listaItemEscala.remove(posAtual);
      tableModel.fireTableDataChanged();
      if (posAtual < listaItemEscala.size()) {
        tableItemEscala.setRowSelectionInterval(posAtual, posAtual);
      } else if (!listaItemEscala.isEmpty()) {
        tableItemEscala.setRowSelectionInterval(listaItemEscala.size() - 1, listaItemEscala.size() - 1);
      }
    }
  }

  private javax.swing.JButton buttonAlterar;
  private javax.swing.JButton buttonExcluir;
  private javax.swing.JButton buttonNovo;
  private javax.swing.JButton buttonCadComunidade;
  private javax.swing.JButton buttonCadAcolito;
  private javax.swing.JButton buttonCadEscala;
  private javax.swing.JButton buttonCadEvento;
  private javax.swing.JPanel jPanel1;
  private javax.swing.JScrollPane jScrollPane1;
  private javax.swing.JTable tableItemEscala;

  @Override
  public void runCallback() {
    // Recarrega sempre: se o formulário foi cancelado, desfaz o que ele mudou no registro.
    {
      listaItemEscala.clear();
      listaItemEscala.addAll(DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista());
      tableModel.fireTableDataChanged();
    }
  }
}
