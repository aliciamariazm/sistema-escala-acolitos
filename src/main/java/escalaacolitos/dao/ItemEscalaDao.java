/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.dao;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.ItemEscala;
import java.util.ArrayList;
/**
 *
 * @author aliciazm
 */
public interface ItemEscalaDao {
    public ArrayList<ItemEscala> getLista();

    public ItemEscala buscar(Entidade itemEscala);

    public boolean inserir(ItemEscala itemEscala);

    public boolean alterar(ItemEscala itemEscala);

    public boolean excluir(ItemEscala itemEscala);
}
