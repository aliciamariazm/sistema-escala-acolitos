package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Escala;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameRegistroEscala extends javax.swing.JFrame implements JanelaRegistro {

  private static final String[] MESES = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
    "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

  private final Escala registro;
  private final UtilOperacaoFeita confirmed;
  private final UtilFrameCallback frameCallback;

  /**
   * @param registro O registro a ser exibido nesta janela.
   * @param confirmed Usado para informar à janela de tabela correspondente se o
   * registro foi salvo ou não.
   * @param frameCallback Usado para acionar a operação necessária na janela de
   * tabela correspondente, quando a janela de registro for encerrada.
   */
  public FrameRegistroEscala(Escala registro, UtilOperacaoFeita confirmed, UtilFrameCallback frameCallback) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.registro = registro;
    this.confirmed = confirmed;
    this.frameCallback = frameCallback;
    mostrarRegistro();
  }

  private void mostrarRegistro() {
    if (registro.getId() >= 0) {
      comboBoxMes.setSelectedIndex(registro.getMes().getValue() - 1);
      spinnerAno.setValue(registro.getAno().getValue());
    } else {
      comboBoxMes.setSelectedIndex(LocalDate.now().getMonthValue() - 1);
      spinnerAno.setValue(LocalDate.now().getYear());
    }
  }

  private void initComponents() {
    comboBoxMes = new javax.swing.JComboBox<>(MESES);
    spinnerAno = new javax.swing.JSpinner(new javax.swing.SpinnerNumberModel(LocalDate.now().getYear(), 2000, 2100, 1));
    spinnerAno.setEditor(new javax.swing.JSpinner.NumberEditor(spinnerAno, "#"));
    buttonSalvar = new javax.swing.JButton("Salvar registro");
    buttonCancelar = new javax.swing.JButton("Cancelar edição");

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Registro de Escala");
    setResizable(false);
    addWindowListener(new java.awt.event.WindowAdapter() {
      @Override
      public void windowClosed(java.awt.event.WindowEvent evt) {
        formWindowClosed(evt);
      }
    });

    buttonSalvar.addActionListener(this::buttonSalvarActionPerformed);
    buttonCancelar.addActionListener(this::buttonCancelarActionPerformed);

    getContentPane().setLayout(new java.awt.GridBagLayout());
    java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
    c.insets = new java.awt.Insets(6, 8, 6, 8);
    c.anchor = java.awt.GridBagConstraints.WEST;
    c.fill = java.awt.GridBagConstraints.HORIZONTAL;
    c.gridy = 0;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Mês"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxMes, c);
    c.gridy = 1;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Ano"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(spinnerAno, c);

    javax.swing.JPanel panelBotoes = new javax.swing.JPanel();
    panelBotoes.add(buttonSalvar);
    panelBotoes.add(buttonCancelar);
    c.gridy = 2;
    c.gridx = 0;
    c.gridwidth = 2;
    getContentPane().add(panelBotoes, c);

    pack();
  }

  private void buttonSalvarActionPerformed(java.awt.event.ActionEvent evt) {
    salvarEdicao();
  }

  private void buttonCancelarActionPerformed(java.awt.event.ActionEvent evt) {
    cancelarEdicao();
    this.dispose();
  }

  private void formWindowClosed(java.awt.event.WindowEvent evt) {
    frameCallback.runCallback();
  }

  private javax.swing.JButton buttonCancelar;
  private javax.swing.JButton buttonSalvar;
  private javax.swing.JComboBox<String> comboBoxMes;
  private javax.swing.JSpinner spinnerAno;

  @Override
  public void salvarEdicao() {
    try {
      registro.setMes(Month.of(comboBoxMes.getSelectedIndex() + 1));
      registro.setAno(Year.of((Integer) spinnerAno.getValue()));
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    boolean resultado;
    if (registro.getId() == -1) {
      resultado = DaoFactory.getDefaultDaoFactory().getEscalaDao().inserir(registro);
    } else {
      resultado = DaoFactory.getDefaultDaoFactory().getEscalaDao().alterar(registro);
    }
    JOptionPane.showMessageDialog(this,
            (resultado ? "Registro foi salvo." : "Erro ao salvar registro."),
            "Edição",
            JOptionPane.WARNING_MESSAGE);
    confirmed.setValue(resultado);
    if (resultado) {
      this.dispose();
    }
  }

  @Override
  public void cancelarEdicao() {
    confirmed.setValue(false);
  }
}
