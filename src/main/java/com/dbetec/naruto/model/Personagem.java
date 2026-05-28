package com.dbetec.naruto.model;

import java.util.ArrayList;

public class Personagem{

	String nome;
	int idade;
	String aldeia;
	ArrayList<String> jutsus;
	int chakra;
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public String getAldeia() {
		return aldeia;
	}
	public void setAldeia(String aldeia) {
		this.aldeia = aldeia;
	}
	public ArrayList<String> getJutsus() {
		return jutsus;
	}
	public void setJutsus(ArrayList<String> jutsus) {
		this.jutsus = jutsus;
	}
	public int getChakra() {
		return chakra;
	}
	public void setChakra(int chakra) {
		this.chakra = chakra;
	}
	@Override
	public String toString(){
		return "Ninja{nome='" + this.nome 
			+ "', idade=" + this.idade 
			+ "', aldeia=" + this.aldeia
			+ "', jutsus=" + this.jutsus  
			+ "', chakra=" + this.chakra  
			+ "}";
	}

}
