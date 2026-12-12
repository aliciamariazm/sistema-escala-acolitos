/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;
import java.time.Month;
import java.time.Year;
/**
 *
 * @author aliciazm
 */
public class Escala implements Entidade {
    private int id_escala;
    private Month mes;
    private Year ano;
    
    public Escala(int id_escala, Month mes, Year ano){
        this.id_escala = id_escala;
        this.mes = mes;
        this.ano = ano;
    }
    
    public Escala(int id_escala){
        this.id_escala = id_escala;
    }

    @Override
    public int getId(){
        return id_escala;
    }
    
    @Override
    public void setId(int id_escala){
        this.id_escala = id_escala;
    }
    
    public Month getMes(){
        return mes;
    }
    
    public void setMes(Month mes){
        this.mes = mes;
    }
    
    public Year getAno(){
        return ano;
    }
    
    public void setAno(Year ano){
        this.ano = ano;
    }

    @Override
    public String toString(){
        if (mes == null || ano == null) {
            return "";
        }
        return String.format("%02d/%d", mes.getValue(), ano.getValue());
    }
}
