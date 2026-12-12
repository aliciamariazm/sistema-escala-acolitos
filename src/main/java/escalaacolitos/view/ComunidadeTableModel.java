package escalaacolitos.view;

import escalaacolitos.model.Comunidade;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class ComunidadeTableModel extends AbstractTableModel {


  private final ArrayList<Comunidade> listaComunidade;

  private final String[] colunas = {
    "Nome", "Rua", "Bairro"
  };

  public ComunidadeTableModel(ArrayList<Comunidade> listaComunidade) {
    super();
    this.listaComunidade = listaComunidade;
  }

  @Override
  public int getRowCount() {
    return listaComunidade.size();
  }

  @Override
  public int getColumnCount() {
    return colunas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    Comunidade linha = listaComunidade.get(rowIndex);
    return switch (columnIndex) {
      case 0 ->
        linha.getNomeComunidade();
      case 1 ->
        linha.getRua();
      case 2 ->
        linha.getBairro();
      default ->
        null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return colunas[column];
  }
}
