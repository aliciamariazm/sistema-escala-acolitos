package escalaacolitos.view;

import escalaacolitos.model.Evento;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class EventoTableModel extends AbstractTableModel {

  private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

  private final ArrayList<Evento> listaEvento;

  private final String[] colunas = {
    "Descrição", "Data", "Hora", "Celebrante", "Comunidade"
  };

  public EventoTableModel(ArrayList<Evento> listaEvento) {
    super();
    this.listaEvento = listaEvento;
  }

  @Override
  public int getRowCount() {
    return listaEvento.size();
  }

  @Override
  public int getColumnCount() {
    return colunas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    Evento linha = listaEvento.get(rowIndex);
    return switch (columnIndex) {
      case 0 ->
        linha.getDescricao();
      case 1 ->
        linha.getDataEvento().format(FORMATO_DATA);
      case 2 ->
        linha.getHoraEvento().format(FORMATO_HORA);
      case 3 ->
        linha.getCelebrante();
      case 4 ->
        linha.getComunidade().getNomeComunidade();
      default ->
        null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return colunas[column];
  }
}
