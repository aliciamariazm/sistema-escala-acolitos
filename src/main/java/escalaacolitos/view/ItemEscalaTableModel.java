package escalaacolitos.view;

import escalaacolitos.model.ItemEscala;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class ItemEscalaTableModel extends AbstractTableModel {


  private final ArrayList<ItemEscala> listaItemEscala;

  private final String[] colunas = {
    "Escala", "Evento", "Comunidade", "Acólito", "Função"
  };

  public ItemEscalaTableModel(ArrayList<ItemEscala> listaItemEscala) {
    super();
    this.listaItemEscala = listaItemEscala;
  }

  @Override
  public int getRowCount() {
    return listaItemEscala.size();
  }

  @Override
  public int getColumnCount() {
    return colunas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    ItemEscala linha = listaItemEscala.get(rowIndex);
    return switch (columnIndex) {
      case 0 ->
        linha.getEscala();
      case 1 ->
        linha.getEvento();
      case 2 ->
        linha.getEvento().getComunidade();
      case 3 ->
        linha.getAcolito();
      case 4 ->
        linha.getFuncao();
      default ->
        null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return colunas[column];
  }
}
