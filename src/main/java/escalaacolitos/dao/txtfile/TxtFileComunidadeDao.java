package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.ComunidadeDao;
import escalaacolitos.model.Comunidade;
import escalaacolitos.model.Entidade;
import escalaacolitos.util.UtilConstantes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Lê e grava comunidades em "dados/comunidade.txt", um campo por linha.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileComunidadeDao implements ComunidadeDao {

  private static final int INDICE_INICIO_REGISTROS = 3;
  private static final int LINHAS_POR_REGISTRO = 4;

  private List<String> lerArquivo() {
    try (InputStreamReader inputStream = new InputStreamReader(
            new FileInputStream(UtilConstantes.CAMINHO_ARQUIVO_COMUNIDADE), StandardCharsets.UTF_8)) {
      return inputStream.readAllLines();
    } catch (FileNotFoundException ex) {
      JOptionPane.showMessageDialog(null, "Arquivo de comunidades não encontrado.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao ler arquivo de comunidades.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return null;
  }

  private void obterRegistrosDeListaDeLinhas(List<String> linhas,
          ArrayList<Comunidade> lista,
          boolean pararEmId,
          Comunidade regProcurado) {
    if (linhas == null) {
      return;
    }
    int numRegistros = Integer.parseInt(linhas.get(1));
    for (int indRegistro = 0; indRegistro < numRegistros; ++indRegistro) {
      int posRegistro = INDICE_INICIO_REGISTROS + LINHAS_POR_REGISTRO * indRegistro;
      int id = Integer.parseInt(linhas.get(posRegistro));
      String nome = linhas.get(posRegistro + 1);
      String rua = linhas.get(posRegistro + 2);
      String bairro = linhas.get(posRegistro + 3);
      if (!pararEmId) {
        lista.add(new Comunidade(id, nome, rua, bairro));
      } else if (id == regProcurado.getId()) {
        regProcurado.setNomeComunidade(nome);
        regProcurado.setRua(rua);
        regProcurado.setBairro(bairro);
        return;
      }
    }
  }

  private int obterMaiorId(ArrayList<Comunidade> lista) {
    int maiorId = -1;
    for (Comunidade e : lista) {
      if (e.getId() > maiorId) {
        maiorId = e.getId();
      }
    }
    return maiorId;
  }

  private boolean salvarListaEmArquivo(ArrayList<Comunidade> lista) {
    try (PrintWriter pw = new PrintWriter(
            new FileWriter(UtilConstantes.CAMINHO_ARQUIVO_COMUNIDADE, StandardCharsets.UTF_8))) {
      pw.println("[Número de registros]");
      pw.println(lista.size());
      pw.println("[Registros]");
      for (Comunidade registro : lista) {
        pw.println(registro.getId());
        pw.println(registro.getNomeComunidade());
        pw.println(registro.getRua());
        pw.println(registro.getBairro());
      }
      return true;
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao escrever em arquivo de comunidades.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return false;
  }

  @Override
  public ArrayList<Comunidade> getLista() {
    ArrayList<Comunidade> listaRegistros = new ArrayList<>();
    obterRegistrosDeListaDeLinhas(lerArquivo(), listaRegistros, false, null);
    return listaRegistros;
  }

  @Override
  public Comunidade buscar(Entidade comunidade) {
    Comunidade regProcurado = new Comunidade(comunidade.getId());
    obterRegistrosDeListaDeLinhas(lerArquivo(), null, true, regProcurado);
    return regProcurado;
  }

  @Override
  public boolean inserir(Comunidade comunidade) {
    ArrayList<Comunidade> lista = getLista();
    comunidade.setId(obterMaiorId(lista) + 1);
    lista.add(comunidade);
    return salvarListaEmArquivo(lista);
  }

  @Override
  public boolean alterar(Comunidade comunidade) {
    ArrayList<Comunidade> lista = getLista();
    for (Comunidade e : lista) {
      if (e.getId() == comunidade.getId()) {
        e.setNomeComunidade(comunidade.getNomeComunidade());
        e.setRua(comunidade.getRua());
        e.setBairro(comunidade.getBairro());
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }

  @Override
  public boolean excluir(Comunidade comunidade) {
    ArrayList<Comunidade> lista = getLista();
    for (int ind = 0; ind < lista.size(); ++ind) {
      if (lista.get(ind).getId() == comunidade.getId()) {
        lista.remove(ind);
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }
}
