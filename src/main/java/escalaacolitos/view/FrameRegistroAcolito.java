package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Acolito;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameRegistroAcolito extends javax.swing.JFrame implements JanelaRegistro {

  private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
          .withResolverStyle(ResolverStyle.STRICT);

  private final Acolito registro;
  private final UtilOperacaoFeita confirmed;
  private final UtilFrameCallback frameCallback;

  /**
   * @param registro O registro a ser exibido nesta janela.
   * @param confirmed Usado para informar à janela de tabela correspondente se o
   * registro foi salvo ou não.
   * @param frameCallback Usado para acionar a operação necessária na janela de
   * tabela correspondente, quando a janela de registro for encerrada.
   */
  public FrameRegistroAcolito(Acolito registro, UtilOperacaoFeita confirmed, UtilFrameCallback frameCallback) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.registro = registro;
    this.confirmed = confirmed;
    this.frameCallback = frameCallback;
    mostrarRegistro();
  }

  private void mostrarRegistro() {
    if (registro.getId() >= 0) {
      textFieldNome.setText(registro.getNome_acolito());
      textFieldDataNasc.setText(registro.getDataNasc() == null ? "" : registro.getDataNasc().format(FORMATO_DATA));
    } else {
      textFieldNome.setText("");
      textFieldDataNasc.setText("");
    }
  }

  private void initComponents() {
    textFieldNome = new javax.swing.JTextField(25);
    textFieldDataNasc = new javax.swing.JTextField(25);
    buttonSalvar = new javax.swing.JButton("Salvar registro");
    buttonCancelar = new javax.swing.JButton("Cancelar edição");

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Registro de Acólito");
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
    getContentPane().add(new javax.swing.JLabel("Nome"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldNome, c);
    c.gridy = 1;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Nascimento (dd/mm/aaaa)"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldDataNasc, c);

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
  private javax.swing.JTextField textFieldDataNasc;
  private javax.swing.JTextField textFieldNome;

  @Override
  public void salvarEdicao() {
    try {
      registro.setNome_acolito(lerTexto(textFieldNome.getText(), "o nome"));
      registro.setDataNasc(lerData(textFieldDataNasc.getText(), "a data de nascimento", false));
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    boolean resultado;
    if (registro.getId() == -1) {
      resultado = DaoFactory.getDefaultDaoFactory().getAcolitoDao().inserir(registro);
    } else {
      resultado = DaoFactory.getDefaultDaoFactory().getAcolitoDao().alterar(registro);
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

  private static String lerTexto(String texto, String campo) {
    if (texto == null || texto.isBlank()) {
      throw new IllegalArgumentException("Preencha " + campo + ".");
    }
    return texto.trim();
  }

  private static LocalDate lerData(String texto, String campo, boolean obrigatorio) {
    if (texto.isBlank()) {
      if (obrigatorio) {
        throw new IllegalArgumentException("Preencha " + campo + ".");
      }
      return null;
    }
    try {
      return LocalDate.parse(texto.trim(), FORMATO_DATA);
    } catch (DateTimeParseException ex) {
      throw new IllegalArgumentException("Confira " + campo + ". O formato válido é dd/mm/aaaa.");
    }
  }
}
