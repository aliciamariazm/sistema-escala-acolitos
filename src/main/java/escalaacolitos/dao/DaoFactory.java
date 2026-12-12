package escalaacolitos.dao;

import escalaacolitos.dao.txtfile.TxtFileDaoFactory;

/**
 * Entrega os DAOs ao resto do programa. Como o sistema só usa arquivos de
 * texto, a fábrica padrão é sempre a TxtFileDaoFactory.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public abstract class DaoFactory {

  private static DaoFactory fabricaPadrao;

  public static DaoFactory getDefaultDaoFactory() {
    if (fabricaPadrao == null) {
      fabricaPadrao = new TxtFileDaoFactory();
    }
    return fabricaPadrao;
  }

  public abstract AcolitoDao getAcolitoDao();

  public abstract EventoDao getEventoDao();

  public abstract ComunidadeDao getComunidadeDao();

  public abstract EscalaDao getEscalaDao();

  public abstract ItemEscalaDao getItemEscalaDao();
}
