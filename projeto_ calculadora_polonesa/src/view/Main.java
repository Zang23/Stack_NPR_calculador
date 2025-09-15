package view;

import controller.NPRController;
import model.Pilha;

public class Main {

	public static void main(String[] args)throws Exception {
		NPRController npc = new NPRController();
		Pilha pilha = new Pilha();
		
		
		npc.inseraValor(pilha, 10);
		npc.inseraValor(pilha, 2);
		int resultado = npc.npr(pilha, "/");
		
		npc.inseraValor(pilha, 9);
		resultado = npc.npr(pilha, "/");
		
		System.out.println(resultado);
	}
	
}
