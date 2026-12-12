package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.EscalaDao;
import escalaacolitos.model.Escala;
import escalaacolitos.service.RegrasEscala;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/**
 *
 * @author aliciazm
 */
public class PainelEscala extends PainelCadastro<Escala> {

  private static final String[] MESES = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
    "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

  public PainelEscala() {
    super(new String[]{"Id", "Mês", "Ano"});
    atualizar();
  }

  private EscalaDao dao() {
    return DaoFactory.getDefaultDaoFactory().getEscalaDao();
  }

  @Override
  protected List<Escala> listar() {
    return dao().getLista();
  }

  @Override
  protected Object[] linha(Escala e) {
    return new Object[]{e.getId(), MESES[e.getMes().getValue() - 1], e.getAno().getValue()};
  }

  @Override
  protected Escala abrirFormulario(Escala registro) {
    LocalDate hoje = LocalDate.now();
    JComboBox<String> mes = new JComboBox<>(MESES);
    mes.setSelectedIndex((registro == null ? hoje.getMonthValue() : registro.getMes().getValue()) - 1);
    JSpinner ano = new JSpinner(new SpinnerNumberModel(
            registro == null ? hoje.getYear() : registro.getAno().getValue(), 2000, 2100, 1));
    ano.setEditor(new JSpinner.NumberEditor(ano, "#"));
    if (mostrarFormulario(registro == null ? "Nova escala" : "Alterar escala",
            new String[]{"Mês", "Ano"}, new JComponent[]{mes, ano})) {
      return new Escala(registro == null ? -1 : registro.getId(),
              Month.of(mes.getSelectedIndex() + 1), Year.of((Integer) ano.getValue()));
    }
    return null;
  }

  @Override
  protected boolean inserir(Escala e) {
    return dao().inserir(e);
  }

  @Override
  protected boolean alterar(Escala e) {
    return dao().alterar(e);
  }

  @Override
  protected boolean excluir(Escala e) {
    return dao().excluir(e);
  }

  @Override
  protected String verificarExclusao(Escala e) {
    return RegrasEscala.verificarExclusao(e);
  }
}
