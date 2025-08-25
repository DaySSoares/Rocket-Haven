/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author souza
 */
public class Evento {
    private int idEvento;
    private LocalDate data;
    private String atracao;
    private int qtdPessoasEsperadas;
    private double valorEntrada;
    private LocalTime hora;
    private LocalTime tempoShow;
    private int ingressosVendidos;

    public Evento(int idEvento, LocalDate data, String atracao, int qtdPessoasEsperadas, double valorEntrada, LocalTime hora, LocalTime tempoShow, int ingressosVendidos) {
        this.idEvento = idEvento;
        this.data = data;
        this.atracao = atracao;
        this.qtdPessoasEsperadas = qtdPessoasEsperadas;
        this.valorEntrada = valorEntrada;
        this.hora = hora;
        this.tempoShow = tempoShow;
        this.ingressosVendidos = ingressosVendidos;
    }

    public Evento() {
    }

    public Evento(int idEvento, LocalDate data, String atracao, int qtdPessoasEsperadas, double valorEntrada, LocalTime hora, LocalTime tempoShow) {
        this.idEvento = idEvento;
        this.data = data;
        this.atracao = atracao;
        this.qtdPessoasEsperadas = qtdPessoasEsperadas;
        this.valorEntrada = valorEntrada;
        this.hora = hora;
        this.tempoShow = tempoShow;
    }

    // GET & SET

    public int getIngressosVendidos() {
        return ingressosVendidos;
    }

    public void setIngressosVendidos(int ingressosVendidos) {
        this.ingressosVendidos = ingressosVendidos;
    }
    
    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public LocalTime getTempoShow() {
        return tempoShow;
    }
    
    public void setTempoShow(LocalTime tempoShow) {
        this.tempoShow = tempoShow;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getAtracao() {
        return atracao;
    }

    public void setAtracao(String atracao) {
        this.atracao = atracao;
    }

    public int getQtdPessoasEsperadas() {
        return qtdPessoasEsperadas;
    }

    public void setQtdPessoasEsperadas(int qtdPessoasEsperadas) {
        this.qtdPessoasEsperadas = qtdPessoasEsperadas;
    }

    public double getValorEntrada() {
        return valorEntrada;
    }

    public void setValorEntrada(double valorEntrada) {
        this.valorEntrada = valorEntrada;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }    
}
