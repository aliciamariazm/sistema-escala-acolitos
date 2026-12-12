package escalaacolitos.view;

import escalaacolitos.model.Escala;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class EscalaTableModel extends AbstractTableModel {

  private static final String[] MESES = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
    "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

  private final ArrayList<Escala> listaEscala;

  private final String[] colunas = {
    "Mês", "Ano"
  };

  public EscalaTableModel(ArrayList<Escala> listaEscala) {
    super();
    this.listaEscala = listaEscala;
  }

  @Override
  public int getRowCount() {
    return listaEscala.size();
  }

  @Override
  public int getColumnCount() {
    return colunas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    Escala linha = listaEscala.get(rowIndex);
    return switch (columnIndex) {
      case 0 ->
        linha.getMes() == null ? "" : MESES[linha.getMes().getValue() - 1];
      case 1 ->
        linha.getAno() == null ? "" : linha.getAno().getValue();
      default ->
        null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return colunas[column];
  }
}
