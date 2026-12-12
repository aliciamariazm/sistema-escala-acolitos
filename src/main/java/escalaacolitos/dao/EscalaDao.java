/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.dao;

import escalaacolitos.model.Entidade;
import escalaacolitos.model.Escala;
import java.util.ArrayList;
/**
 *
 * @author aliciazm
 */
public interface EscalaDao {
    public ArrayList<Escala> getLista();

    public Escala buscar(Entidade escala);

    public boolean inserir(Escala escala);

    public boolean alterar(Escala escala);

    public boolean excluir(Escala escala);
}
