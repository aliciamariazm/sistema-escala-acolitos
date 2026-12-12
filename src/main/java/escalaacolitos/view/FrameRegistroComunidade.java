package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Comunidade;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameRegistroComunidade extends javax.swing.JFrame implements JanelaRegistro {

  private final Comunidade registro;
  private final UtilOperacaoFeita confirmed;
  private final UtilFrameCallback frameCallback;

  /**
   * @param registro O registro a ser exibido nesta janela.
   * @param confirmed Usado para informar à janela de tabela correspondente se o
   * registro foi salvo ou não.
   * @param frameCallback Usado para acionar a operação necessária na janela de
   * tabela correspondente, quando a janela de registro for encerrada.
   */
  public FrameRegistroComunidade(Comunidade registro, UtilOperacaoFeita confirmed, UtilFrameCallback frameCallback) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.registro = registro;
    this.confirmed = confirmed;
    this.frameCallback = frameCallback;
    mostrarRegistro();
  }

  private void mostrarRegistro() {
    if (registro.getId() >= 0) {
      textFieldNome.setText(registro.getNomeComunidade());
      textFieldRua.setText(registro.getRua());
      textFieldBairro.setText(registro.getBairro());
    } else {
      textFieldNome.setText("");
      textFieldRua.setText("");
      textFieldBairro.setText("");
    }
  }

  private void initComponents() {
    textFieldNome = new javax.swing.JTextField(25);
    textFieldRua = new javax.swing.JTextField(25);
    textFieldBairro = new javax.swing.JTextField(25);
    buttonSalvar = new javax.swing.JButton("Salvar registro");
    buttonCancelar = new javax.swing.JButton("Cancelar edição");

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Registro de Comunidade");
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
    getContentPane().add(new javax.swing.JLabel("Rua"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldRua, c);
    c.gridy = 2;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Bairro"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldBairro, c);

    javax.swing.JPanel panelBotoes = new javax.swing.JPanel();
    panelBotoes.add(buttonSalvar);
    panelBotoes.add(buttonCancelar);
    c.gridy = 3;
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
  private javax.swing.JTextField textFieldBairro;
  private javax.swing.JTextField textFieldNome;
  private javax.swing.JTextField textFieldRua;

  @Override
  public void salvarEdicao() {
    try {
      registro.setNomeComunidade(lerTexto(textFieldNome.getText(), "o nome"));
      registro.setRua(lerTexto(textFieldRua.getText(), "a rua"));
      registro.setBairro(lerTexto(textFieldBairro.getText(), "o bairro"));
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    boolean resultado;
    if (registro.getId() == -1) {
      resultado = DaoFactory.getDefaultDaoFactory().getComunidadeDao().inserir(registro);
    } else {
      resultado = DaoFactory.getDefaultDaoFactory().getComunidadeDao().alterar(registro);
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
}
