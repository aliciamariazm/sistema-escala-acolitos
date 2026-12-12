package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.AcolitoDao;
import escalaacolitos.dao.ComunidadeDao;
import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.EscalaDao;
import escalaacolitos.dao.EventoDao;
import escalaacolitos.dao.ItemEscalaDao;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileDaoFactory extends DaoFactory {

  private AcolitoDao acolitoDao;
  private ComunidadeDao comunidadeDao;
  private EscalaDao escalaDao;
  private EventoDao eventoDao;
  private ItemEscalaDao itemEscalaDao;

  @Override
  public ComunidadeDao getComunidadeDao() {
    if (comunidadeDao == null) {
      comunidadeDao = new TxtFileComunidadeDao();
    }
    return comunidadeDao;
  }

  @Override
  public AcolitoDao getAcolitoDao() {
    if (acolitoDao == null) {
      acolitoDao = new TxtFileAcolitoDao();
    }
    return acolitoDao;
  }

  @Override
  public EscalaDao getEscalaDao() {
    if (escalaDao == null) {
      escalaDao = new TxtFileEscalaDao();
    }
    return escalaDao;
  }

  @Override
  public EventoDao getEventoDao() {
    if (eventoDao == null) {
      eventoDao = new TxtFileEventoDao();
    }
    return eventoDao;
  }

  @Override
  public ItemEscalaDao getItemEscalaDao() {
    if (itemEscalaDao == null) {
      itemEscalaDao = new TxtFileItemEscalaDao();
    }
    return itemEscalaDao;
  }
}
