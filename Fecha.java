package examen;

/**
 * @author DAW01
 * @version 1.0
 */
public class Fecha {
	/**
	 * @serialField Atributo de la clase que indica true si la fecha es valida y false si no lo es
	 */
	public static boolean fechaValida;
	
	/**
	 * Este es un método que verifica una fecha, devolverá true si la fecha es válida y 
	 * false si no lo es
	 * 
	 * @param anio El año de la fecha
	 * @param mes El mes de la fecha
	 * @param dia El dia de la fecha
	 * @return Devuelve true si la fecha es correcta y false si no lo es, siguiendo las condiciones implementadas
	 */
	public static boolean validarFecha(int anio, int mes, int dia) {
		fechaValida = false;
		if ((dia > 0) && (mes > 0) && (anio > 0)) {
			if ((mes <= 12) && (dia <= 31)) {
				if (mes == 2) {
					fechaValida = dia <= 28;
				} else if (mes % 2 == 0) {
					fechaValida = dia <= 30;
				} else {
					fechaValida = dia <= 31;
				}
			}
		}
		return fechaValida;
	}
}