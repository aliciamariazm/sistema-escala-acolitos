package escalaacolitos.view;

import escalaacolitos.model.Acolito;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class AcolitoTableModel extends AbstractTableModel {

  private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

  private final ArrayList<Acolito> listaAcolito;

  private final String[] colunas = {
    "Nome", "Data de nascimento"
  };

  public AcolitoTableModel(ArrayList<Acolito> listaAcolito) {
    super();
    this.listaAcolito = listaAcolito;
  }

  @Override
  public int getRowCount() {
    return listaAcolito.size();
  }

  @Override
  public int getColumnCount() {
    return colunas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    Acolito linha = listaAcolito.get(rowIndex);
    return switch (columnIndex) {
      case 0 ->
        linha.getNome_acolito();
      case 1 ->
        linha.getDataNasc() == null ? "" : linha.getDataNasc().format(FORMATO_DATA);
      default ->
        null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return colunas[column];
  }
}
