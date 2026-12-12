/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;
import java.time.LocalDate;
/**
 *
 * @author aliciazm
 */
public class Acolito implements Entidade {
    private int id_acolito;
    private String nome_acolito;
    private LocalDate dataNasc;
    
    /*MÉTODOS CONSTRUTORES*/
    public Acolito(int id_acolito, String nome_acolito, LocalDate dataNasc){
        this.id_acolito = id_acolito;
        this.nome_acolito = nome_acolito;
        this.dataNasc = dataNasc;
    }
      
    public Acolito(int id_acolito){
        this.id_acolito = id_acolito;
        nome_acolito = "";
    }

    /*GETTERS E SETTERS*/
    @Override
    public int getId(){
        return id_acolito;
    }
    
    @Override
    public void setId(int id_acolito){
        this.id_acolito = id_acolito;
    }
    
    public void setNome_acolito(String nome_acolito){
        this.nome_acolito = nome_acolito;
    }
    
    public String getNome_acolito(){
        return nome_acolito;
    }
    
    public void setDataNasc(LocalDate dataNasc){
        this.dataNasc = dataNasc;
    }
    
    public LocalDate getDataNasc(){
        return dataNasc;
    }

    @Override
    public String toString(){
        return nome_acolito;
    }
    
}
