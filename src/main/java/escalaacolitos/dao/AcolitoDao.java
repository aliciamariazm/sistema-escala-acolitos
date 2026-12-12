/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.dao;
import escalaacolitos.model.Entidade;
import escalaacolitos.model.Acolito;
import java.util.ArrayList;
/**
 *
 * @author aliciazm
 */
public interface AcolitoDao {
    public ArrayList<Acolito> getLista();

    public Acolito buscar(Entidade acolito);

    public boolean inserir(Acolito acolito);

    public boolean alterar(Acolito acolito);

    public boolean excluir(Acolito acolito);
}
