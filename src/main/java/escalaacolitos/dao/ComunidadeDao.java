/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.dao;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Comunidade;
import java.util.ArrayList;
/**
 *
 * @author aliciazm
 */
public interface ComunidadeDao {
    public ArrayList<Comunidade> getLista();

    public Comunidade buscar(Entidade comunidade);

    public boolean inserir(Comunidade comunidade);

    public boolean alterar(Comunidade comunidade);

    public boolean excluir(Comunidade comunidade);
}
