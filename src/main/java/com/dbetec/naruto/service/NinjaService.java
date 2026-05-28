package com.dbetec.naruto.service;

import com.dbetec.naruto.interfaces.NinjaInterface;
import com.dbetec.naruto.model.Personagem;

public class NinjaService implements NinjaInterface {
	
	public String ExibirInformacoesDoPersonagem(Personagem personagem){
		return personagem.toString();
	}

	public void aumentaDiminuiChakra(Personagem personagem, int quantidadeDeAumento){
		int chakraAumentado = personagem.getChakra() + quantidadeDeAumento;
		personagem.setChakra(chakraAumentado);
	}

	@Override
	public String usarJutsu() {
		return "Ninja usou jutsu";
	}

	@Override
	public String desviar() {
		return "Ninja desviou do ataque";
	}


}

