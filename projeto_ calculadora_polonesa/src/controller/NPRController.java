package controller;

import model.Pilha;

public class NPRController {

	public NPRController(){
		super();
	}
	
	public void inseraValor(Pilha p, int valor) {
		p.push(valor);
	}
	
	public int npr(Pilha p, String op) {
		
		try {
			int a = p.pop();
			int b = p.pop();
			int resultado = 0;
			
			switch (op) {
				case "+":
					resultado = a + b;
					p.push(resultado);
					return resultado;
				case "-":
					resultado = b - a;
					p.push(resultado);
					return resultado;
				case "*":
					resultado = a * b;
					p.push(resultado);
					return resultado;
				case "/":
					resultado = b / a;
					p.push(resultado);
					return resultado;
				default:
					System.err.println("Operação invalida");
			}
		}catch(Exception e) {
			System.err.println("Valores insuficientes.");
			
		}
		return 0;
	}
		
	
}
