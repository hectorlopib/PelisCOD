package main;

import javax.swing.SwingUtilities;

import Presentacion.Evento;
import Presentacion.Controlador.Controlador;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				Controlador.getInstance().accion(Evento.GUI_TIENDAPELIS, null);
			}
		});
	}

}
