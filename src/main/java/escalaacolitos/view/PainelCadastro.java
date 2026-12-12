package escalaacolitos.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Base das abas de cadastro: uma tabela com os registros e os botões Novo,
 * Alterar e Excluir. Cada aba diz quais colunas mostrar e como montar o
 * formulário.
 *
 * @author aliciazm
 */
public abstract class PainelCadastro<T> extends JPanel {

  protected static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  protected static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

  private final DefaultTableModel modeloTabela;
  private final JTable tabela;
  private List<T> registros = new ArrayList<>();

  protected PainelCadastro(String[] colunas) {
    super(new BorderLayout(8, 8));
    modeloTabela = new DefaultTableModel(colunas, 0) {
      @Override
      public boolean isCellEditable(int linha, int coluna) {
        return false;
      }
    };
    tabela = new JTable(modeloTabela);
    tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    tabela.setAutoCreateRowSorter(true);
    tabela.getColumnModel().getColumn(0).setMaxWidth(50);

    JButton novo = new JButton("Novo");
    JButton alterar = new JButton("Alterar");
    JButton excluir = new JButton("Excluir");
    novo.addActionListener(e -> {
      T registro = abrirFormulario(null);
      if (registro != null && !inserir(registro)) {
        erro("Não foi possível salvar.");
      }
      atualizar();
    });
    alterar.addActionListener(e -> {
      T selecionado = selecionado();
      if (selecionado == null) {
        return;
      }
      T registro = abrirFormulario(selecionado);
      if (registro != null && !alterar(registro)) {
        erro("Não foi possível salvar.");
      }
      atualizar();
    });
    excluir.addActionListener(e -> {
      T selecionado = selecionado();
      if (selecionado == null) {
        return;
      }
      String impedimento = verificarExclusao(selecionado);
      if (impedimento != null) {
        erro(impedimento);
        return;
      }
      int resposta = JOptionPane.showConfirmDialog(this, "Excluir \"" + selecionado + "\"?",
              "Confirmar", JOptionPane.YES_NO_OPTION);
      if (resposta == JOptionPane.YES_OPTION) {
        excluir(selecionado);
        atualizar();
      }
    });

    JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
    botoes.add(novo);
    botoes.add(alterar);
    botoes.add(excluir);
    add(botoes, BorderLayout.NORTH);
    add(new JScrollPane(tabela), BorderLayout.CENTER);
  }

  /** Relê os registros do arquivo e redesenha a tabela. */
  public final void atualizar() {
    registros = listar();
    modeloTabela.setRowCount(0);
    for (T registro : registros) {
      modeloTabela.addRow(linha(registro));
    }
  }

  private T selecionado() {
    int linha = tabela.getSelectedRow();
    if (linha < 0) {
      JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
      return null;
    }
    return registros.get(tabela.convertRowIndexToModel(linha));
  }

  protected abstract List<T> listar();

  protected abstract Object[] linha(T registro);

  /** Mostra o formulário. Recebe null para um registro novo. Devolve null se cancelado. */
  protected abstract T abrirFormulario(T registro);

  protected abstract boolean inserir(T registro);

  protected abstract boolean alterar(T registro);

  protected abstract boolean excluir(T registro);

  protected String verificarExclusao(T registro) {
    return null;
  }

  // ---------- utilidades para os formulários ----------

  /** Mostra um formulário com rótulos e campos. Devolve true se a pessoa clicou em OK. */
  protected boolean mostrarFormulario(String titulo, String[] rotulos, JComponent[] campos) {
    JPanel painel = new JPanel(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(4, 4, 4, 4);
    c.anchor = GridBagConstraints.WEST;
    for (int i = 0; i < rotulos.length; i++) {
      c.gridy = i;
      c.gridx = 0;
      c.fill = GridBagConstraints.NONE;
      c.weightx = 0;
      painel.add(new JLabel(rotulos[i]), c);
      c.gridx = 1;
      c.fill = GridBagConstraints.HORIZONTAL;
      c.weightx = 1;
      painel.add(campos[i], c);
    }
    return JOptionPane.showConfirmDialog(this, painel, titulo, JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION;
  }

  protected void erro(String mensagem) {
    JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
  }

  protected static String formatar(LocalDate data) {
    return data == null ? "" : data.format(FORMATO_DATA);
  }

  protected static String formatar(LocalTime hora) {
    return hora == null ? "" : hora.format(FORMATO_HORA);
  }

  /** Converte dd/MM/aaaa. Lança IllegalArgumentException com uma mensagem clara. */
  protected static LocalDate lerData(String texto, String campo, boolean obrigatorio) {
    if (texto.isBlank()) {
      if (obrigatorio) {
        throw new IllegalArgumentException("Preencha " + campo + ".");
      }
      return null;
    }
    try {
      return LocalDate.parse(texto.trim(), FORMATO_DATA);
    } catch (DateTimeParseException ex) {
      throw new IllegalArgumentException(campo + " deve estar no formato dd/mm/aaaa.");
    }
  }

  protected static LocalTime lerHora(String texto, String campo) {
    try {
      return LocalTime.parse(texto.trim(), FORMATO_HORA);
    } catch (DateTimeParseException ex) {
      throw new IllegalArgumentException(campo + " deve estar no formato hh:mm.");
    }
  }

  protected static String lerTexto(String texto, String campo) {
    if (texto.isBlank()) {
      throw new IllegalArgumentException("Preencha " + campo + ".");
    }
    if (texto.contains("\n")) {
      throw new IllegalArgumentException(campo + " não pode ter quebra de linha.");
    }
    return texto.trim();
  }
}
