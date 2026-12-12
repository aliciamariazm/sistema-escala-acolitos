package escalaacolitos.view;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.ItemEscalaDao;
import escalaacolitos.model.Acolito;
import escalaacolitos.model.Escala;
import escalaacolitos.model.Evento;
import escalaacolitos.model.ItemEscala;
import escalaacolitos.service.RegrasEscala;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JComponent;

/**
 * Aba principal do sistema: quem serve em qual evento, e com qual função.
 *
 * @author aliciazm
 */
public class PainelItemEscala extends PainelCadastro<ItemEscala> {

  private static final String[] FUNCOES = {"Cerimoniário", "Turiferário", "Naveteiro",
    "Cruciferário", "Ceroferário", "Librífero", "Acólito"};

  public PainelItemEscala() {
    super(new String[]{"Id", "Escala", "Evento", "Comunidade", "Acólito", "Função"});
    atualizar();
  }

  private ItemEscalaDao dao() {
    return DaoFactory.getDefaultDaoFactory().getItemEscalaDao();
  }

  @Override
  protected List<ItemEscala> listar() {
    return dao().getLista();
  }

  @Override
  protected Object[] linha(ItemEscala i) {
    return new Object[]{i.getId(), i.getEscala(), i.getEvento(), i.getEvento().getComunidade(),
      i.getAcolito(), i.getFuncao()};
  }

  @Override
  protected ItemEscala abrirFormulario(ItemEscala registro) {
    DaoFactory fabrica = DaoFactory.getDefaultDaoFactory();
    List<Escala> escalas = fabrica.getEscalaDao().getLista();
    List<Evento> eventos = fabrica.getEventoDao().getLista();
    List<Acolito> acolitos = fabrica.getAcolitoDao().getLista();
    if (escalas.isEmpty() || eventos.isEmpty() || acolitos.isEmpty()) {
      erro("Cadastre ao menos uma escala, um evento e um acólito antes.");
      return null;
    }
    JComboBox<Escala> escala = new JComboBox<>(escalas.toArray(Escala[]::new));
    JComboBox<Evento> evento = new JComboBox<>(eventos.toArray(Evento[]::new));
    JComboBox<Acolito> acolito = new JComboBox<>(acolitos.toArray(Acolito[]::new));
    JComboBox<String> funcao = new JComboBox<>(FUNCOES);
    funcao.setEditable(true);
    if (registro != null) {
      PainelEvento.selecionarPorId(escala, registro.getEscala().getId());
      PainelEvento.selecionarPorId(evento, registro.getEvento().getId());
      PainelEvento.selecionarPorId(acolito, registro.getAcolito().getId());
      funcao.setSelectedItem(registro.getFuncao());
    }
    while (mostrarFormulario(registro == null ? "Escalar acólito" : "Alterar escalação",
            new String[]{"Escala", "Evento", "Acólito", "Função"},
            new JComponent[]{escala, evento, acolito, funcao})) {
      try {
        ItemEscala item = new ItemEscala(registro == null ? -1 : registro.getId(),
                (Escala) escala.getSelectedItem(), (Evento) evento.getSelectedItem(),
                (Acolito) acolito.getSelectedItem(),
                lerTexto(String.valueOf(funcao.getSelectedItem()), "a função"));
        String conflito = RegrasEscala.verificarItem(item);
        if (conflito == null) {
          return item;
        }
        erro(conflito);
      } catch (IllegalArgumentException ex) {
        erro(ex.getMessage());
      }
    }
    return null;
  }

  @Override
  protected boolean inserir(ItemEscala i) {
    return dao().inserir(i);
  }

  @Override
  protected boolean alterar(ItemEscala i) {
    return dao().alterar(i);
  }

  @Override
  protected boolean excluir(ItemEscala i) {
    return dao().excluir(i);
  }
}
