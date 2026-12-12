package escalaacolitos.service;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.model.Acolito;
import escalaacolitos.model.Comunidade;
import escalaacolitos.model.Escala;
import escalaacolitos.model.Evento;
import escalaacolitos.model.ItemEscala;

/**
 * Regras do sistema que não dependem de tela nem da forma de gravar.
 * Cada método devolve null quando a operação é permitida, ou o motivo do
 * impedimento.
 *
 * @author aliciazm
 */
public class RegrasEscala {

  private RegrasEscala() {
  }

  /** Impede escalar o mesmo acólito em dois eventos na mesma data e hora. */
  public static String verificarItem(ItemEscala item) {
    Evento evento = item.getEvento();
    for (ItemEscala outro : DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista()) {
      if (outro.getId() == item.getId()) {
        continue;
      }
      boolean mesmoAcolito = outro.getAcolito().getId() == item.getAcolito().getId();
      Evento outroEvento = outro.getEvento();
      boolean mesmoHorario = outroEvento.getDataEvento() != null
              && outroEvento.getDataEvento().equals(evento.getDataEvento())
              && outroEvento.getHoraEvento().equals(evento.getHoraEvento());
      if (mesmoAcolito && mesmoHorario) {
        return item.getAcolito() + " já está escalado em " + outroEvento + ".";
      }
    }
    return null;
  }

  public static String verificarExclusao(Comunidade comunidade) {
    for (Evento e : DaoFactory.getDefaultDaoFactory().getEventoDao().getLista()) {
      if (e.getComunidade().getId() == comunidade.getId()) {
        return "Há eventos nesta comunidade. Exclua os eventos antes.";
      }
    }
    return null;
  }

  public static String verificarExclusao(Acolito acolito) {
    for (ItemEscala i : DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista()) {
      if (i.getAcolito().getId() == acolito.getId()) {
        return "Este acólito está em uma escala. Remova-o da escala antes.";
      }
    }
    return null;
  }

  public static String verificarExclusao(Evento evento) {
    for (ItemEscala i : DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista()) {
      if (i.getEvento().getId() == evento.getId()) {
        return "Há acólitos escalados neste evento. Remova-os da escala antes.";
      }
    }
    return null;
  }

  public static String verificarExclusao(Escala escala) {
    for (ItemEscala i : DaoFactory.getDefaultDaoFactory().getItemEscalaDao().getLista()) {
      if (i.getEscala().getId() == escala.getId()) {
        return "Esta escala tem acólitos escalados. Remova-os antes.";
      }
    }
    return null;
  }
}
