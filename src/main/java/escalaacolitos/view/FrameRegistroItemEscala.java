package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Acolito;
import escalaacolitos.model.Escala;
import escalaacolitos.model.Evento;
import escalaacolitos.model.ItemEscala;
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
public class FrameRegistroItemEscala extends javax.swing.JFrame implements JanelaRegistro {

  private final ItemEscala registro;
  private final UtilOperacaoFeita confirmed;
  private final UtilFrameCallback frameCallback;
  private ArrayList<Escala> listaEscala;
  private ArrayList<Evento> listaEvento;
  private ArrayList<Acolito> listaAcolito;

  /**
   * @param registro O registro a ser exibido nesta janela.
   * @param confirmed Usado para informar à janela de tabela correspondente se o
   * registro foi salvo ou não.
   * @param frameCallback Usado para acionar a operação necessária na janela de
   * tabela correspondente, quando a janela de registro for encerrada.
   */
  public FrameRegistroItemEscala(ItemEscala registro, UtilOperacaoFeita confirmed, UtilFrameCallback frameCallback) {
    initComponents();
    this.setLocationRelativeTo(null);
    this.registro = registro;
    this.confirmed = confirmed;
    this.frameCallback = frameCallback;
    carregarComboBoxEscala();
    carregarComboBoxEvento();
    carregarComboBoxAcolito();
    mostrarRegistro();
  }

  private void carregarComboBoxEscala() {
    listaEscala = DaoFactory.getDefaultDaoFactory().getEscalaDao().getLista();
    comboBoxEscala.removeAllItems();
    for (Escala item : listaEscala) {
      comboBoxEscala.addItem(item.toString());
    }
    if (!listaEscala.isEmpty()) {
      comboBoxEscala.setSelectedIndex(0);
    }
  }

  private void carregarComboBoxEvento() {
    listaEvento = DaoFactory.getDefaultDaoFactory().getEventoDao().getLista();
    comboBoxEvento.removeAllItems();
    for (Evento item : listaEvento) {
      comboBoxEvento.addItem(item.toString());
    }
    if (!listaEvento.isEmpty()) {
      comboBoxEvento.setSelectedIndex(0);
    }
  }

  private void carregarComboBoxAcolito() {
    listaAcolito = DaoFactory.getDefaultDaoFactory().getAcolitoDao().getLista();
    comboBoxAcolito.removeAllItems();
    for (Acolito item : listaAcolito) {
      comboBoxAcolito.addItem(item.toString());
    }
    if (!listaAcolito.isEmpty()) {
      comboBoxAcolito.setSelectedIndex(0);
    }
  }

  private void mostrarRegistro() {
    if (registro.getId() >= 0) {
      for (int i = 0; i < listaEscala.size(); i++) {
        if (listaEscala.get(i).getId() == registro.getEscala().getId()) {
          comboBoxEscala.setSelectedIndex(i);
        }
      }
      for (int i = 0; i < listaEvento.size(); i++) {
        if (listaEvento.get(i).getId() == registro.getEvento().getId()) {
          comboBoxEvento.setSelectedIndex(i);
        }
      }
      for (int i = 0; i < listaAcolito.size(); i++) {
        if (listaAcolito.get(i).getId() == registro.getAcolito().getId()) {
          comboBoxAcolito.setSelectedIndex(i);
        }
      }
      comboBoxFuncao.setSelectedItem(registro.getFuncao());
    } else {
      comboBoxFuncao.setSelectedIndex(0);
    }
  }

  private void initComponents() {
    comboBoxEscala = new javax.swing.JComboBox<>();
    comboBoxEvento = new javax.swing.JComboBox<>();
    comboBoxAcolito = new javax.swing.JComboBox<>();
    comboBoxFuncao = new javax.swing.JComboBox<>(new String[]{"Cerimoniário", "Turiferário", "Naveteiro",
      "Cruciferário", "Ceroferário", "Librífero", "Acólito"});
    comboBoxFuncao.setEditable(true);
    buttonSalvar = new javax.swing.JButton("Salvar registro");
    buttonCancelar = new javax.swing.JButton("Cancelar edição");

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setTitle("Escalar Acólito");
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
    getContentPane().add(new javax.swing.JLabel("Escala"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxEscala, c);
    c.gridy = 1;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Evento"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxEvento, c);
    c.gridy = 2;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Acólito"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxAcolito, c);
    c.gridy = 3;
    c.gridx = 0;
    c.weightx = 0;
    getContentPane().add(new javax.swing.JLabel("Função"), c);
    c.gridx = 1;
    c.weightx = 1;
    getContentPane().add(comboBoxFuncao, c);

    javax.swing.JPanel panelBotoes = new javax.swing.JPanel();
    panelBotoes.add(buttonSalvar);
    panelBotoes.add(buttonCancelar);
    c.gridy = 4;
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
  private javax.swing.JComboBox<String> comboBoxAcolito;
  private javax.swing.JComboBox<String> comboBoxEscala;
  private javax.swing.JComboBox<String> comboBoxEvento;
  private javax.swing.JComboBox<String> comboBoxFuncao;

  @Override
  public void salvarEdicao() {
    try {
      if (comboBoxEscala.getSelectedIndex() < 0) {
        throw new IllegalArgumentException("Não há registros de escala. Cadastre um antes de continuar.");
      }
      registro.setEscala(listaEscala.get(comboBoxEscala.getSelectedIndex()));
      if (comboBoxEvento.getSelectedIndex() < 0) {
        throw new IllegalArgumentException("Não há registros de evento. Cadastre um antes de continuar.");
      }
      registro.setEvento(listaEvento.get(comboBoxEvento.getSelectedIndex()));
      if (comboBoxAcolito.getSelectedIndex() < 0) {
        throw new IllegalArgumentException("Não há registros de acólito. Cadastre um antes de continuar.");
      }
      registro.setAcolito(listaAcolito.get(comboBoxAcolito.getSelectedIndex()));
      registro.setFuncao(lerTexto(String.valueOf(comboBoxFuncao.getSelectedItem()), "a função"));
      String conflito = RegrasEscala.verificarItem(registro);
      if (conflito != null) {
        throw new IllegalArgumentException(conflito);
      }
    } catch (IllegalArgumentException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    boolean resultado;
    if (registro.getId() == -1) {
      resultado = DaoFactory.getDefaultDaoFactory().getItemEscalaDao().inserir(registro);
    } else {
      resultado = DaoFactory.getDefaultDaoFactory().getItemEscalaDao().alterar(registro);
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
