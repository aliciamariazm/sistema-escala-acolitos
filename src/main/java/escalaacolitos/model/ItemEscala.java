/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;

/**
 *
 * @author aliciazm
 */
public class ItemEscala implements Entidade{
    private int id_itemEscala;
    
    @Override
    public int getId(){
        return id_itemEscala;
    }
    
    @Override
    public void setId(int id_itemEscala){
        this.id_itemEscala = id_itemEscala;
    }
}
