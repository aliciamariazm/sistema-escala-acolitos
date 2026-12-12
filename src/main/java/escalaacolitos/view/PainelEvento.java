package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.EventoDao;
import escalaacolitos.model.Comunidade;
import escalaacolitos.model.Evento;
import escalaacolitos.service.RegrasEscala;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTextField;

/**
 *
 * @author aliciazm
 */
public class PainelEvento extends PainelCadastro<Evento> {

  public PainelEvento() {
    super(new String[]{"Id", "Descrição", "Data", "Hora", "Celebrante", "Comunidade"});
    atualizar();
  }

  private EventoDao dao() {
    return DaoFactory.getDefaultDaoFactory().getEventoDao();
  }

  @Override
  protected List<Evento> listar() {
    return dao().getLista();
  }

  @Override
  protected Object[] linha(Evento e) {
    return new Object[]{e.getId(), e.getDescricao(), formatar(e.getDataEvento()),
      formatar(e.getHoraEvento()), e.getCelebrante(), e.getComunidade()};
  }

  @Override
  protected Evento abrirFormulario(Evento registro) {
    List<Comunidade> comunidades = DaoFactory.getDefaultDaoFactory().getComunidadeDao().getLista();
    if (comunidades.isEmpty()) {
      erro("Cadastre uma comunidade antes de criar eventos.");
      return null;
    }
    JComboBox<Comunidade> comunidade = new JComboBox<>(comunidades.toArray(Comunidade[]::new));
    if (registro != null) {
      selecionarPorId(comunidade, registro.getComunidade().getId());
    }
    JTextField descricao = new JTextField(registro == null ? "" : registro.getDescricao(), 25);
    JTextField data = new JTextField(registro == null ? "" : formatar(registro.getDataEvento()), 10);
    JTextField hora = new JTextField(registro == null ? "" : formatar(registro.getHoraEvento()), 5);
    JTextField celebrante = new JTextField(registro == null ? "" : registro.getCelebrante(), 25);
    while (mostrarFormulario(registro == null ? "Novo evento" : "Alterar evento",
            new String[]{"Descrição", "Data (dd/mm/aaaa)", "Hora (hh:mm)", "Celebrante", "Comunidade"},
            new JComponent[]{descricao, data, hora, celebrante, comunidade})) {
      try {
        return new Evento(registro == null ? -1 : registro.getId(),
                lerTexto(celebrante.getText(), "o celebrante"),
                lerTexto(descricao.getText(), "a descrição"),
                lerData(data.getText(), "A data", true),
                lerHora(hora.getText(), "A hora"),
                (Comunidade) comunidade.getSelectedItem());
      } catch (IllegalArgumentException ex) {
        erro(ex.getMessage());
      }
    }
    return null;
  }

  static <E extends escalaacolitos.model.Entidade> void selecionarPorId(JComboBox<E> combo, int id) {
    for (int i = 0; i < combo.getItemCount(); i++) {
      if (combo.getItemAt(i).getId() == id) {
        combo.setSelectedIndex(i);
        return;
      }
    }
  }

  @Override
  protected boolean inserir(Evento e) {
    return dao().inserir(e);
  }

  @Override
  protected boolean alterar(Evento e) {
    return dao().alterar(e);
  }

  @Override
  protected boolean excluir(Evento e) {
    return dao().excluir(e);
  }

  @Override
  protected String verificarExclusao(Evento e) {
    return RegrasEscala.verificarExclusao(e);
  }
}
