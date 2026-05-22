package validaciones;

public class CheckTexto {

	public static boolean estaVacio(String texto) {
		boolean esVacio = false;
		
		if (texto == null || texto.isBlank()) {
			esVacio = true;
		}
		
		return (esVacio);
	}
	
	public static boolean longitudExacta(String texto, int longitud) {
		boolean mideEso = false;
		
		if (!estaVacio(texto) && texto.trim().length() == longitud) {
			mideEso = true;
		}
		
		return (mideEso);
	}
	
	public static boolean esUnEmail(String texto) {
		
		boolean esUnEmail = false;
		String[] fragmentos = null;
		

		if (!estaVacio(texto)) {
			fragmentos = texto.split("@");
			
			if (fragmentos.length == 2) {
				if (!estaVacio(fragmentos[0]) && !estaVacio(fragmentos[1])) {
					if (fragmentos[1].contains(".") && !fragmentos[1].startsWith(".") && !fragmentos[1].endsWith(".")) {
						esUnEmail = true;
					}
				}
			}
		}
		
		return (esUnEmail);
	}
	
	public static boolean tieneMayus(String texto) {
		boolean tiene = false;
		
		if (!estaVacio(texto)) {
			for (int i = 0; i < texto.length(); i++) {
				if (texto.charAt(i) >= 'A' && texto.charAt(i) <= 'Z') {
					tiene = true;
				}
			}
		}
		
		return (tiene);
	}
	
	public static boolean tieneMinus(String texto) {
		boolean tiene = false;
		
		if (!estaVacio(texto)) {
			for (int i = 0; i < texto.length(); i++) {
				if (texto.charAt(i) >= 'a' && texto.charAt(i) <= 'z') {
					tiene = true;
				}
			}
		}
		
		return (tiene);
	}
	
	public static boolean soloLetras(String texto) {
		boolean soloLetras = true;
		
		if (!estaVacio(texto)) {
			for (int i = 0; i < texto.length(); i++) {
				if ((texto.charAt(i) < 'A' || texto.charAt(i) > 'Z') && (texto.charAt(i) < 'a' || texto.charAt(i) > 'z')) {
					soloLetras = false;
				}
			}
		}
		else {
			soloLetras = false;
		}
		
		return (soloLetras);
	}
	
	public static boolean soloAlfaNumerico(String texto) {
		boolean esAlfaNum = true;
		
		if (!estaVacio(texto)) {
			for (int i = 0; i < texto.length(); i++) {
				if ((texto.charAt(i) < 'A' || texto.charAt(i) > 'Z')
						&& (texto.charAt(i) < 'a' || texto.charAt(i) > 'z')
						&& (texto.charAt(i) < '0' || texto.charAt(i) > '9')) {
					esAlfaNum = false;
				}
			}
		}
		else {
			esAlfaNum = false;
		}
		
		return (esAlfaNum);
	}
	
	
	public static boolean esRutaParaBD(String texto) {
		boolean esCorrecto = false;
		String[] fragmentos = null;
		
		if (!estaVacio(texto) && texto.startsWith("jdbc:mysql://")) {
			
			texto = texto.substring(13);
			
			if (texto.contains("/")) {
				
				fragmentos = texto.split("/");
				
				if (fragmentos.length == 2 && !fragmentos[0].isBlank() && !fragmentos[1].isBlank()) {
					
					if (fragmentos[0].contains(":")) {
						
						fragmentos = fragmentos[0].split(":");
						
						if (fragmentos.length == 2 && CheckNum.esUnNumero(fragmentos[1])) {
							
							fragmentos = fragmentos[0].split("\\.");
							
							if (fragmentos.length == 4) {
								
								esCorrecto = true;
								
								for (int i = 0; i < fragmentos.length; i++) {
									if (!CheckNum.esEntero(fragmentos[i]) || !CheckNum.esCeroOMayor(fragmentos[i])) {
										esCorrecto = false;
									}
									else if (Integer.parseInt(fragmentos[i]) < 0 || Integer.parseInt(fragmentos[i]) > 255){
										esCorrecto = false;
									}
								}
								
							}
							
						}
					}
				}
			}
		}
		
		
		return (esCorrecto);
	}
	
}
