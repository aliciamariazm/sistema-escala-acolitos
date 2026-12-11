/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;

/**
 *
 * @author aliciazm
 */
public class Acolito implements Entidade {
    private int id_acolito;
    private String nome_acolito;
    
    @Override
    public int getId(){
        return id_acolito;
    }
    
    @Override
    public void setId(int id_acolito){
        this.id_acolito = id_acolito;
    }
}
