package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.ItemEscalaDao;
import escalaacolitos.model.Acolito;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Escala;
import escalaacolitos.model.Evento;
import escalaacolitos.model.ItemEscala;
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
 * Lê e grava itens de escala em "dados/itemEscala.txt", um campo por linha.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileItemEscalaDao implements ItemEscalaDao {

  private static final int INDICE_INICIO_REGISTROS = 3;
  private static final int LINHAS_POR_REGISTRO = 5;

  private List<String> lerArquivo() {
    try (InputStreamReader inputStream = new InputStreamReader(
            new FileInputStream(UtilConstantes.CAMINHO_ARQUIVO_ITEMESCALA), StandardCharsets.UTF_8)) {
      return inputStream.readAllLines();
    } catch (FileNotFoundException ex) {
      JOptionPane.showMessageDialog(null, "Arquivo de itens de escala não encontrado.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao ler arquivo de itens de escala.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return null;
  }

  private void obterRegistrosDeListaDeLinhas(List<String> linhas,
          ArrayList<ItemEscala> lista,
          boolean pararEmId,
          ItemEscala regProcurado) {
    if (linhas == null) {
      return;
    }
    int numRegistros = Integer.parseInt(linhas.get(1));
    for (int indRegistro = 0; indRegistro < numRegistros; ++indRegistro) {
      int posRegistro = INDICE_INICIO_REGISTROS + LINHAS_POR_REGISTRO * indRegistro;
      int id = Integer.parseInt(linhas.get(posRegistro));
      DaoFactory fabrica = DaoFactory.getDefaultDaoFactory();
      Escala escala = fabrica.getEscalaDao()
              .buscar(new Escala(Integer.parseInt(linhas.get(posRegistro + 1))));
      Evento evento = fabrica.getEventoDao()
              .buscar(new Evento(Integer.parseInt(linhas.get(posRegistro + 2))));
      Acolito acolito = fabrica.getAcolitoDao()
              .buscar(new Acolito(Integer.parseInt(linhas.get(posRegistro + 3))));
      String funcao = linhas.get(posRegistro + 4);
      if (!pararEmId) {
        lista.add(new ItemEscala(id, escala, evento, acolito, funcao));
      } else if (id == regProcurado.getId()) {
        regProcurado.setEscala(escala);
        regProcurado.setEvento(evento);
        regProcurado.setAcolito(acolito);
        regProcurado.setFuncao(funcao);
        return;
      }
    }
  }

  private int obterMaiorId(ArrayList<ItemEscala> lista) {
    int maiorId = -1;
    for (ItemEscala e : lista) {
      if (e.getId() > maiorId) {
        maiorId = e.getId();
      }
    }
    return maiorId;
  }

  private boolean salvarListaEmArquivo(ArrayList<ItemEscala> lista) {
    try (PrintWriter pw = new PrintWriter(
            new FileWriter(UtilConstantes.CAMINHO_ARQUIVO_ITEMESCALA, StandardCharsets.UTF_8))) {
      pw.println("[Número de registros]");
      pw.println(lista.size());
      pw.println("[Registros]");
      for (ItemEscala registro : lista) {
        pw.println(registro.getId());
        pw.println(registro.getEscala().getId());
        pw.println(registro.getEvento().getId());
        pw.println(registro.getAcolito().getId());
        pw.println(registro.getFuncao());
      }
      return true;
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao escrever em arquivo de itens de escala.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return false;
  }

  @Override
  public ArrayList<ItemEscala> getLista() {
    ArrayList<ItemEscala> listaRegistros = new ArrayList<>();
    obterRegistrosDeListaDeLinhas(lerArquivo(), listaRegistros, false, null);
    return listaRegistros;
  }

  @Override
  public ItemEscala buscar(Entidade itemEscala) {
    ItemEscala regProcurado = new ItemEscala(itemEscala.getId());
    obterRegistrosDeListaDeLinhas(lerArquivo(), null, true, regProcurado);
    return regProcurado;
  }

  @Override
  public boolean inserir(ItemEscala itemEscala) {
    ArrayList<ItemEscala> lista = getLista();
    itemEscala.setId(obterMaiorId(lista) + 1);
    lista.add(itemEscala);
    return salvarListaEmArquivo(lista);
  }

  @Override
  public boolean alterar(ItemEscala itemEscala) {
    ArrayList<ItemEscala> lista = getLista();
    for (ItemEscala e : lista) {
      if (e.getId() == itemEscala.getId()) {
        e.setEscala(itemEscala.getEscala());
        e.setEvento(itemEscala.getEvento());
        e.setAcolito(itemEscala.getAcolito());
        e.setFuncao(itemEscala.getFuncao());
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }

  @Override
  public boolean excluir(ItemEscala itemEscala) {
    ArrayList<ItemEscala> lista = getLista();
    for (int ind = 0; ind < lista.size(); ++ind) {
      if (lista.get(ind).getId() == itemEscala.getId()) {
        lista.remove(ind);
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }
}
