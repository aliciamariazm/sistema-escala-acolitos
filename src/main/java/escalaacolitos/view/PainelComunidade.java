package escalaacolitos.view;

import escalaacolitos.dao.ComunidadeDao;
import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Comunidade;
import escalaacolitos.service.RegrasEscala;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JTextField;

/**
 *
 * @author aliciazm
 */
public class PainelComunidade extends PainelCadastro<Comunidade> {

  public PainelComunidade() {
    super(new String[]{"Id", "Nome", "Rua", "Bairro"});
    atualizar();
  }

  private ComunidadeDao dao() {
    return DaoFactory.getDefaultDaoFactory().getComunidadeDao();
  }

  @Override
  protected List<Comunidade> listar() {
    return dao().getLista();
  }

  @Override
  protected Object[] linha(Comunidade c) {
    return new Object[]{c.getId(), c.getNomeComunidade(), c.getRua(), c.getBairro()};
  }

  @Override
  protected Comunidade abrirFormulario(Comunidade registro) {
    JTextField nome = new JTextField(registro == null ? "" : registro.getNomeComunidade(), 25);
    JTextField rua = new JTextField(registro == null ? "" : registro.getRua(), 25);
    JTextField bairro = new JTextField(registro == null ? "" : registro.getBairro(), 25);
    while (mostrarFormulario(registro == null ? "Nova comunidade" : "Alterar comunidade",
            new String[]{"Nome", "Rua", "Bairro"}, new JComponent[]{nome, rua, bairro})) {
      try {
        return new Comunidade(registro == null ? -1 : registro.getId(),
                lerTexto(nome.getText(), "o nome"),
                lerTexto(rua.getText(), "a rua"),
                lerTexto(bairro.getText(), "o bairro"));
      } catch (IllegalArgumentException ex) {
        erro(ex.getMessage());
      }
    }
    return null;
  }

  @Override
  protected boolean inserir(Comunidade c) {
    return dao().inserir(c);
  }

  @Override
  protected boolean alterar(Comunidade c) {
    return dao().alterar(c);
  }

  @Override
  protected boolean excluir(Comunidade c) {
    return dao().excluir(c);
  }

  @Override
  protected String verificarExclusao(Comunidade c) {
    return RegrasEscala.verificarExclusao(c);
  }
}
