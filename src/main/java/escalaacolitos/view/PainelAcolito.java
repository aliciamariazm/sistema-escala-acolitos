package escalaacolitos.view;

import escalaacolitos.dao.AcolitoDao;
import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Acolito;
import escalaacolitos.service.RegrasEscala;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JTextField;

/**
 *
 * @author aliciazm
 */
public class PainelAcolito extends PainelCadastro<Acolito> {

  public PainelAcolito() {
    super(new String[]{"Id", "Nome", "Data de nascimento"});
    atualizar();
  }

  private AcolitoDao dao() {
    return DaoFactory.getDefaultDaoFactory().getAcolitoDao();
  }

  @Override
  protected List<Acolito> listar() {
    return dao().getLista();
  }

  @Override
  protected Object[] linha(Acolito a) {
    return new Object[]{a.getId(), a.getNome_acolito(), formatar(a.getDataNasc())};
  }

  @Override
  protected Acolito abrirFormulario(Acolito registro) {
    JTextField nome = new JTextField(registro == null ? "" : registro.getNome_acolito(), 25);
    JTextField dataNasc = new JTextField(registro == null ? "" : formatar(registro.getDataNasc()), 10);
    while (mostrarFormulario(registro == null ? "Novo acólito" : "Alterar acólito",
            new String[]{"Nome", "Nascimento (dd/mm/aaaa)"}, new JComponent[]{nome, dataNasc})) {
      try {
        return new Acolito(registro == null ? -1 : registro.getId(),
                lerTexto(nome.getText(), "o nome"),
                lerData(dataNasc.getText(), "A data de nascimento", false));
      } catch (IllegalArgumentException ex) {
        erro(ex.getMessage());
      }
    }
    return null;
  }

  @Override
  protected boolean inserir(Acolito a) {
    return dao().inserir(a);
  }

  @Override
  protected boolean alterar(Acolito a) {
    return dao().alterar(a);
  }

  @Override
  protected boolean excluir(Acolito a) {
    return dao().excluir(a);
  }

  @Override
  protected String verificarExclusao(Acolito a) {
    return RegrasEscala.verificarExclusao(a);
  }
}
