package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.EscalaDao;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Escala;
import escalaacolitos.util.UtilConstantes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.Month;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Lê e grava escalas em "dados/escala.txt", um campo por linha.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileEscalaDao implements EscalaDao {

  private static final int INDICE_INICIO_REGISTROS = 3;
  private static final int LINHAS_POR_REGISTRO = 3;

  private List<String> lerArquivo() {
    try (InputStreamReader inputStream = new InputStreamReader(
            new FileInputStream(UtilConstantes.CAMINHO_ARQUIVO_ESCALA), StandardCharsets.UTF_8)) {
      return inputStream.readAllLines();
    } catch (FileNotFoundException ex) {
      JOptionPane.showMessageDialog(null, "Arquivo de escalas não encontrado.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao ler arquivo de escalas.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return null;
  }

  private void obterRegistrosDeListaDeLinhas(List<String> linhas,
          ArrayList<Escala> lista,
          boolean pararEmId,
          Escala regProcurado) {
    if (linhas == null) {
      return;
    }
    int numRegistros = Integer.parseInt(linhas.get(1));
    for (int indRegistro = 0; indRegistro < numRegistros; ++indRegistro) {
      int posRegistro = INDICE_INICIO_REGISTROS + LINHAS_POR_REGISTRO * indRegistro;
      int id = Integer.parseInt(linhas.get(posRegistro));
      Month mes = Month.of(Integer.parseInt(linhas.get(posRegistro + 1)));
      Year ano = Year.of(Integer.parseInt(linhas.get(posRegistro + 2)));
      if (!pararEmId) {
        lista.add(new Escala(id, mes, ano));
      } else if (id == regProcurado.getId()) {
        regProcurado.setMes(mes);
        regProcurado.setAno(ano);
        return;
      }
    }
  }

  private int obterMaiorId(ArrayList<Escala> lista) {
    int maiorId = -1;
    for (Escala e : lista) {
      if (e.getId() > maiorId) {
        maiorId = e.getId();
      }
    }
    return maiorId;
  }

  private boolean salvarListaEmArquivo(ArrayList<Escala> lista) {
    try (PrintWriter pw = new PrintWriter(
            new FileWriter(UtilConstantes.CAMINHO_ARQUIVO_ESCALA, StandardCharsets.UTF_8))) {
      pw.println("[Número de registros]");
      pw.println(lista.size());
      pw.println("[Registros]");
      for (Escala registro : lista) {
        pw.println(registro.getId());
        pw.println(registro.getMes().getValue());
        pw.println(registro.getAno().getValue());
      }
      return true;
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao escrever em arquivo de escalas.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return false;
  }

  @Override
  public ArrayList<Escala> getLista() {
    ArrayList<Escala> listaRegistros = new ArrayList<>();
    obterRegistrosDeListaDeLinhas(lerArquivo(), listaRegistros, false, null);
    return listaRegistros;
  }

  @Override
  public Escala buscar(Entidade escala) {
    Escala regProcurado = new Escala(escala.getId());
    obterRegistrosDeListaDeLinhas(lerArquivo(), null, true, regProcurado);
    return regProcurado;
  }

  @Override
  public boolean inserir(Escala escala) {
    ArrayList<Escala> lista = getLista();
    escala.setId(obterMaiorId(lista) + 1);
    lista.add(escala);
    return salvarListaEmArquivo(lista);
  }

  @Override
  public boolean alterar(Escala escala) {
    ArrayList<Escala> lista = getLista();
    for (Escala e : lista) {
      if (e.getId() == escala.getId()) {
        e.setMes(escala.getMes());
        e.setAno(escala.getAno());
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }

  @Override
  public boolean excluir(Escala escala) {
    ArrayList<Escala> lista = getLista();
    for (int ind = 0; ind < lista.size(); ++ind) {
      if (lista.get(ind).getId() == escala.getId()) {
        lista.remove(ind);
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }
}
