package validaciones;

public class CheckNum {
	
	
	
	public static boolean esUnNumero(String texto) {
		boolean esUnNumero = true;
		
		if(CheckTexto.estaVacio(texto)) {
			esUnNumero = false;
		}
		else {
			
			try {
				Double.parseDouble(texto);
				
			} catch (NumberFormatException error) {
				esUnNumero = false;
			}
		}
		
		return (esUnNumero);
	}
	
	public static boolean esCeroOMayor(String texto) {
		boolean esCeroOMayor = false;
		
		if (!CheckTexto.estaVacio(texto) && esUnNumero(texto)) {
			if (Double.parseDouble(texto) >= 0) {
				esCeroOMayor = true;
			}
		}
		
		return (esCeroOMayor);
	}
	
	public static boolean mayorQueCero(String texto) {
		boolean esCeroOMayor = false;
		
		if (esUnNumero(texto)) {
			if (Double.parseDouble(texto) > 0) {
				esCeroOMayor = true;
			}
		}
		
		return (esCeroOMayor);
	}
	
	public static boolean esInt(String texto) {
		boolean esUnInt = true;
		
		if (!CheckTexto.estaVacio(texto)) {
			
			try {
				Integer.parseInt(texto);
				
			} catch (NumberFormatException error) {
				esUnInt = false;
			}
		}
		
		else {
			esUnInt = false;
		}
		
		return (esUnInt);
	}
	
	public static boolean esEntero(String texto) {
		boolean esEntero = true;
		
		if (!CheckTexto.estaVacio(texto)) {
			
			try {
				Long.parseLong(texto);
				
			} catch (NumberFormatException error) {
				esEntero = false;
			}
		}
		
		else {
			esEntero = false;
		}
		
		return (esEntero);
	}
	
}
