package escalaacolitos.dao.txtfile;

import escalaacolitos.dao.DaoFactory;
import escalaacolitos.dao.EventoDao;
import escalaacolitos.model.Comunidade;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Evento;
import escalaacolitos.util.UtilConstantes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Lê e grava eventos em "dados/evento.txt", um campo por linha.
 *
 * @author aliciazm
 * Baseado no PetShop de Alexandre Romanelli.
 */
public class TxtFileEventoDao implements EventoDao {

  private static final int INDICE_INICIO_REGISTROS = 3;
  private static final int LINHAS_POR_REGISTRO = 6;

  private List<String> lerArquivo() {
    try (InputStreamReader inputStream = new InputStreamReader(
            new FileInputStream(UtilConstantes.CAMINHO_ARQUIVO_EVENTO), StandardCharsets.UTF_8)) {
      return inputStream.readAllLines();
    } catch (FileNotFoundException ex) {
      JOptionPane.showMessageDialog(null, "Arquivo de eventos não encontrado.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao ler arquivo de eventos.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return null;
  }

  private void obterRegistrosDeListaDeLinhas(List<String> linhas,
          ArrayList<Evento> lista,
          boolean pararEmId,
          Evento regProcurado) {
    if (linhas == null) {
      return;
    }
    int numRegistros = Integer.parseInt(linhas.get(1));
    for (int indRegistro = 0; indRegistro < numRegistros; ++indRegistro) {
      int posRegistro = INDICE_INICIO_REGISTROS + LINHAS_POR_REGISTRO * indRegistro;
      int id = Integer.parseInt(linhas.get(posRegistro));
      int idComunidade = Integer.parseInt(linhas.get(posRegistro + 1));
      Comunidade comunidade = DaoFactory.getDefaultDaoFactory().getComunidadeDao()
              .buscar(new Comunidade(idComunidade));
      String celebrante = linhas.get(posRegistro + 2);
      String descricao = linhas.get(posRegistro + 3);
      LocalDate data = LocalDate.parse(linhas.get(posRegistro + 4));
      LocalTime hora = LocalTime.parse(linhas.get(posRegistro + 5));
      if (!pararEmId) {
        lista.add(new Evento(id, celebrante, descricao, data, hora, comunidade));
      } else if (id == regProcurado.getId()) {
        regProcurado.setComunidade(comunidade);
        regProcurado.setCelebrante(celebrante);
        regProcurado.setDescricao(descricao);
        regProcurado.setDataEvento(data);
        regProcurado.setHoraEvento(hora);
        return;
      }
    }
  }

  private int obterMaiorId(ArrayList<Evento> lista) {
    int maiorId = -1;
    for (Evento e : lista) {
      if (e.getId() > maiorId) {
        maiorId = e.getId();
      }
    }
    return maiorId;
  }

  private boolean salvarListaEmArquivo(ArrayList<Evento> lista) {
    try (PrintWriter pw = new PrintWriter(
            new FileWriter(UtilConstantes.CAMINHO_ARQUIVO_EVENTO, StandardCharsets.UTF_8))) {
      pw.println("[Número de registros]");
      pw.println(lista.size());
      pw.println("[Registros]");
      for (Evento registro : lista) {
        pw.println(registro.getId());
        pw.println(registro.getComunidade().getId());
        pw.println(registro.getCelebrante());
        pw.println(registro.getDescricao());
        pw.println(registro.getDataEvento());
        pw.println(registro.getHoraEvento());
      }
      return true;
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(null, "Falha ao escrever em arquivo de eventos.",
              "Erro", JOptionPane.ERROR_MESSAGE);
    }
    return false;
  }

  @Override
  public ArrayList<Evento> getLista() {
    ArrayList<Evento> listaRegistros = new ArrayList<>();
    obterRegistrosDeListaDeLinhas(lerArquivo(), listaRegistros, false, null);
    return listaRegistros;
  }

  @Override
  public Evento buscar(Entidade evento) {
    Evento regProcurado = new Evento(evento.getId());
    obterRegistrosDeListaDeLinhas(lerArquivo(), null, true, regProcurado);
    return regProcurado;
  }

  @Override
  public boolean inserir(Evento evento) {
    ArrayList<Evento> lista = getLista();
    evento.setId(obterMaiorId(lista) + 1);
    lista.add(evento);
    return salvarListaEmArquivo(lista);
  }

  @Override
  public boolean alterar(Evento evento) {
    ArrayList<Evento> lista = getLista();
    for (Evento e : lista) {
      if (e.getId() == evento.getId()) {
        e.setComunidade(evento.getComunidade());
        e.setCelebrante(evento.getCelebrante());
        e.setDescricao(evento.getDescricao());
        e.setDataEvento(evento.getDataEvento());
        e.setHoraEvento(evento.getHoraEvento());
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }

  @Override
  public boolean excluir(Evento evento) {
    ArrayList<Evento> lista = getLista();
    for (int ind = 0; ind < lista.size(); ++ind) {
      if (lista.get(ind).getId() == evento.getId()) {
        lista.remove(ind);
        return salvarListaEmArquivo(lista);
      }
    }
    return false;
  }
}
