/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package escalaacolitos.model;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aliciazm
 */
public class Evento implements Entidade{
    private int id_evento;
    private String celebrante;
    private String descricao;
    private LocalDate data_evento;
    private LocalTime hora_evento;
    private Comunidade comunidade;
    
    public Evento(int id_evento, String celebrante, String descricao, LocalDate data_evento, LocalTime hora_evento, Comunidade comunidade){
        this.id_evento = id_evento;
        this.celebrante = celebrante;
        this.descricao = descricao;
        this.data_evento = data_evento;
        this.hora_evento = hora_evento;
        this.comunidade = comunidade;
    }
    
    public Evento(int id_evento){
        this.id_evento = id_evento;
        descricao = "";
    }

    @Override
    public int getId(){
        return id_evento;
    }
    
    @Override
    public void setId(int id_evento){
        this.id_evento = id_evento;
    }
        
    public String getCelebrante(){
        return celebrante;
    }
    
    public void setCelebrante(String celebrante){
        this.celebrante = celebrante;
    }
    
    public String getDescricao(){
        return descricao;
    }
    
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    
    public LocalDate getDataEvento(){
        return data_evento;
    }
    
    public void setDataEvento(LocalDate data_evento){
        this.data_evento = data_evento;
    }
    
    public LocalTime getHoraEvento(){
        return hora_evento;
    }
    
    public void setHoraEvento(LocalTime hora_evento){
        this.hora_evento = hora_evento;
    }
    
    public Comunidade getComunidade(){
        return comunidade;
    }
    
    public void setComunidade(Comunidade comunidade){
        this.comunidade = comunidade;
    }

    @Override
    public String toString(){
        if (data_evento == null || hora_evento == null) {
            return descricao;
        }
        return descricao + " - " + data_evento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + " " + hora_evento.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
