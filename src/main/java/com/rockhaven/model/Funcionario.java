/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.model;

import java.util.Date;

/**
 *
 * @author souza
 */
public class Funcionario {
    private String nome;
    private String cpf;
    private Date nascimento;
    private String tel;
    private String email;
    private String cargo;
    private String status;
    private int idFunc;

    public Funcionario() {
    }

    public Funcionario(String nome, String cpf, Date nascimento, String tel, String email, String cargo, String status, int idFunc) {
        this.nome = nome;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.tel = tel;
        this.email = email;
        this.cargo = cargo;
        this.status = status;
        this.idFunc = idFunc;
    }

    // GET & SET
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Date getNascimento() {
        return nascimento;
    }

    public void setNascimento(Date nascimento) {
        this.nascimento = nascimento;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getIdFunc() {
        return idFunc;
    }

    public void setIdFunc(int idFunc) {
        this.idFunc = idFunc;
    }
    
    
}
