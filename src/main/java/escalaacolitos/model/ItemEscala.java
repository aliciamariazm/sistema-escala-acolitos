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
    private Acolito acolito;
    private Evento evento;
    private Escala escala;
    private String funcao;
    
    public ItemEscala(int id_itemEscala, Escala escala, Evento evento, Acolito acolito, String funcao){
        this.id_itemEscala = id_itemEscala;
        this.escala = escala;
        this.evento = evento;
        this.acolito = acolito;
        this.funcao = funcao;
    }

    public ItemEscala(int id_itemEscala){
        this.id_itemEscala = id_itemEscala;
    }
    
    @Override
    public int getId(){
        return id_itemEscala;
    }
    
    @Override
    public void setId(int id_itemEscala){
        this.id_itemEscala = id_itemEscala;
    }
    
    public Acolito getAcolito(){
        return acolito;
    }
    
    public void setAcolito(Acolito acolito){
        this.acolito = acolito;
    }
    
    public Evento getEvento(){
        return evento;
    }
    
    public void setEvento(Evento evento){
        this.evento = evento;
    }
    
    public Escala getEscala(){
        return escala;
    }
    
    public void setEscala(Escala escala){
        this.escala = escala;
    }
    
    public void setFuncao(String funcao){
        this.funcao = funcao;
    }
    
    public String getFuncao(){
        return funcao;
    }

    @Override
    public String toString(){
        return acolito + " - " + funcao;
    }
}
