/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;

/**
 *
 * @author aliciazm
 */
public class Comunidade implements Entidade{
    private int id_comunidade;
    private String nome_comunidade;
    private String rua;
    private String bairro;
    
    @Override
    public void setId(int id_comunidade){
        this.id_comunidade = id_comunidade;
    }
    
    @Override
    public int getId(){
        return id_comunidade;
    }
    
    public String getNomeComunidade(){
        return nome_comunidade;
    }
    
    public void setNomeComunidade(String nome_comunidade){
        this.nome_comunidade = nome_comunidade;
    }
    
    public String getRua(){
        return rua;
    }
    
    public void setRua(String rua){
        this.rua = rua;
    }
    
    public String getBairro(){
        return bairro;
    }
    
    public void setBairro(String bairro){
        this.bairro = bairro;
    }
}
