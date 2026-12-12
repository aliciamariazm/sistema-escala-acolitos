/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.dao;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Evento;
import java.util.ArrayList;
/**
 *
 * @author aliciazm
 */
public interface EventoDao {
    public ArrayList<Evento> getLista();

    public Evento buscar(Entidade evento);

    public boolean inserir(Evento evento);

    public boolean alterar(Evento evento);

    public boolean excluir(Evento evento);
}
