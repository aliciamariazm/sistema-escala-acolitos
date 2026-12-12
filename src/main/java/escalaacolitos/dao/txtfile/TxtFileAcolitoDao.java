package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.AcolitoDao;
import escalaacolitos.model.Acolito;
import escalaacolitos.model.Entidade;
import escalaacolitos.util.UtilConstantes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Lê e grava acólitos em "dados/acolito.txt", um campo por linha.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileAcolitoDao implements AcolitoDao {

  private static final int INDICE_INICIO_REGISTROS = 3;
  private static final int LINHAS_POR_REGISTRO = 3;

  private List<String> lerArquivo() {
    try (InputStreamReader inputStream = new InputStreamReader(
            new FileInputStream(UtilConstantes.CAMINHO_ARQUIVO_ACOLITO), StandardCharsets.UTF_8)) {
      return inputStream.readAllLines();
    } catch (FileNotFoundException ex) {
      JOptionPane.showMessageDialog(null, "Arquivo de acólitos não encontrado.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao ler arquivo de acólitos.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return null;
  }

  private LocalDate lerData(String texto) {
    return texto.isBlank() ? null : LocalDate.parse(texto);
  }

  private void obterRegistrosDeListaDeLinhas(List<String> linhas,
          ArrayList<Acolito> lista,
          boolean pararEmId,
          Acolito regProcurado) {
    if (linhas == null) {
      return;
    }
    int numRegistros = Integer.parseInt(linhas.get(1));
    for (int indRegistro = 0; indRegistro < numRegistros; ++indRegistro) {
      int posRegistro = INDICE_INICIO_REGISTROS + LINHAS_POR_REGISTRO * indRegistro;
      int id = Integer.parseInt(linhas.get(posRegistro));
      String nome = linhas.get(posRegistro + 1);
      LocalDate dataNasc = lerData(linhas.get(posRegistro + 2));
      if (!pararEmId) {
        lista.add(new Acolito(id, nome, dataNasc));
      } else if (id == regProcurado.getId()) {
        regProcurado.setNome_acolito(nome);
        regProcurado.setDataNasc(dataNasc);
        return;
      }
    }
  }

  private int obterMaiorId(ArrayList<Acolito> lista) {
    int maiorId = -1;
    for (Acolito e : lista) {
      if (e.getId() > maiorId) {
        maiorId = e.getId();
      }
    }
    return maiorId;
  }

  private boolean salvarListaEmArquivo(ArrayList<Acolito> lista) {
    try (PrintWriter pw = new PrintWriter(
            new FileWriter(UtilConstantes.CAMINHO_ARQUIVO_ACOLITO, StandardCharsets.UTF_8))) {
      pw.println("[Número de registros]");
      pw.println(lista.size());
      pw.println("[Registros]");
      for (Acolito registro : lista) {
        pw.println(registro.getId());
        pw.println(registro.getNome_acolito());
        pw.println(registro.getDataNasc() == null ? "" : registro.getDataNasc());
      }
      return true;
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao escrever em arquivo de acólitos.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return false;
  }

  @Override
  public ArrayList<Acolito> getLista() {
    ArrayList<Acolito> listaRegistros = new ArrayList<>();
    obterRegistrosDeListaDeLinhas(lerArquivo(), listaRegistros, false, null);
    return listaRegistros;
  }

  @Override
  public Acolito buscar(Entidade acolito) {
    Acolito regProcurado = new Acolito(acolito.getId());
    obterRegistrosDeListaDeLinhas(lerArquivo(), null, true, regProcurado);
    return regProcurado;
  }

  @Override
  public boolean inserir(Acolito acolito) {
    ArrayList<Acolito> lista = getLista();
    acolito.setId(obterMaiorId(lista) + 1);
    lista.add(acolito);
    return salvarListaEmArquivo(lista);
  }

  @Override
  public boolean alterar(Acolito acolito) {
    ArrayList<Acolito> lista = getLista();
    for (Acolito e : lista) {
      if (e.getId() == acolito.getId()) {
        e.setNome_acolito(acolito.getNome_acolito());
        e.setDataNasc(acolito.getDataNasc());
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }

  @Override
  public boolean excluir(Acolito acolito) {
    ArrayList<Acolito> lista = getLista();
    for (int ind = 0; ind < lista.size(); ++ind) {
      if (lista.get(ind).getId() == acolito.getId()) {
        lista.remove(ind);
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }
}
