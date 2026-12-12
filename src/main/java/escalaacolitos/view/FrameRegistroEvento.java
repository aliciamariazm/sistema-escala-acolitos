package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Comunidade;
import escalaacolitos.model.Evento;
import escalaacolitos.util.UtilFrameCallback;
import escalaacolitos.util.UtilOperacaoFeita;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class FrameRegistroEvento extends javax.swing.JFrame implements JanelaRegistro {

  private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
          .withResolverStyle(ResolverStyle.STRICT);
  private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

  private final Evento registro;
  private final UtilOperacaoFeita confirmed;
  private final UtilFrameCallback frameCallback;
  private ArrayList<Comunidade> listaComunidade;

  /**
   * @param registro O registro a ser exibido nesta janela.
   * @param confirmed Usado para informar à janela de tabela correspondente se o
   * registro foi salvo ou não.
   * @param frameCallback Usado para acionar a operação necessária na janela de
   * tabela correspondente, quando a janela de registro for encerrada.
   */
  public FrameRegistroEvento(Evento registro, UtilOperacaoFeita confirmed, UtilFrameCallback frameCallback) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.registro = registro;
    this.confirmed = confirmed;
    this.frameCallback = frameCallback;
    carregarComboBoxComunidade();
    mostrarRegistro();
  }

  private void carregarComboBoxComunidade() {
    listaComunidade = DaoFactory.getDefaultDaoFactory().getComunidadeDao().getLista();
    comboBoxComunidade.removeAllItems();
    for (Comunidade item : listaComunidade) {
      comboBoxComunidade.addItem(item.toString());
    }
    if (!listaComunidade.isEmpty()) {
      comboBoxComunidade.setSelectedIndex(0);
    }
  }

  private void mostrarRegistro() {
    if (registro.getId() >= 0) {
      textFieldDescricao.setText(registro.getDescricao());
      textFieldData.setText(registro.getDataEvento() == null ? "" : registro.getDataEvento().format(FORMATO_DATA));
      textFieldHora.setText(registro.getHoraEvento().format(FORMATO_HORA));
      textFieldCelebrante.setText(registro.getCelebrante());
      for (int i = 0; i < listaComunidade.size(); i++) {
        if (listaComunidade.get(i).getId() == registro.getComunidade().getId()) {
          comboBoxComunidade.setSelectedIndex(i);
        }
      }
    } else {
      textFieldDescricao.setText("");
      textFieldData.setText("");
      textFieldHora.setText("");
      textFieldCelebrante.setText("");
    }
  }

  private void initComponents() {
    textFieldDescricao = new javax.swing.JTextField(25);
    textFieldData = new javax.swing.JTextField(25);
    textFieldHora = new javax.swing.JTextField(25);
    textFieldCelebrante = new javax.swing.JTextField(25);
    comboBoxComunidade = new javax.swing.JComboBox<>();
    buttonSalvar = new javax.swing.JButton("Salvar registro");
    buttonCancelar = new javax.swing.JButton("Cancelar edição");

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Registro de Evento");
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
    getContentPane().add(new javax.swing.JLabel("Descrição"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldDescricao, c);
    c.gridy = 1;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Data (dd/mm/aaaa)"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldData, c);
    c.gridy = 2;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Hora (hh:mm)"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldHora, c);
    c.gridy = 3;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Celebrante"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(textFieldCelebrante, c);
    c.gridy = 4;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Comunidade"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxComunidade, c);

    javax.swing.JPanel panelBotoes = new javax.swing.JPanel();
    panelBotoes.add(buttonSalvar);
    panelBotoes.add(buttonCancelar);
    c.gridy = 5;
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
  private javax.swing.JComboBox<String> comboBoxComunidade;
  private javax.swing.JTextField textFieldCelebrante;
  private javax.swing.JTextField textFieldData;
  private javax.swing.JTextField textFieldDescricao;
  private javax.swing.JTextField textFieldHora;

  @Override
  public void salvarEdicao() {
    try {
      registro.setDescricao(lerTexto(textFieldDescricao.getText(), "a descrição"));
      registro.setDataEvento(lerData(textFieldData.getText(), "a data", true));
      registro.setHoraEvento(lerHora(textFieldHora.getText(), "a hora"));
      registro.setCelebrante(lerTexto(textFieldCelebrante.getText(), "o celebrante"));
      if (comboBoxComunidade.getSelectedIndex() < 0) {
        throw new IllegalArgumentException("Não há registros de comunidade. Cadastre um antes de continuar.");
      }
      registro.setComunidade(listaComunidade.get(comboBoxComunidade.getSelectedIndex()));
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    boolean resultado;
    if (registro.getId() == -1) {
      resultado = DaoFactory.getDefaultDaoFactory().getEventoDao().inserir(registro);
    } else {
      resultado = DaoFactory.getDefaultDaoFactory().getEventoDao().alterar(registro);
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

  private static LocalTime lerHora(String texto, String campo) {
    try {
      return LocalTime.parse(texto.trim(), FORMATO_HORA);
    } catch (DateTimeParseException ex) {
      throw new IllegalArgumentException("Confira " + campo + ". O formato válido é hh:mm.");
    }
  }
}
