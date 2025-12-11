package redsocial;

	public class perfil {

		private String nombreusuario;
		private String nombrevisible;
		private String biografia;
		private String pais;
		private int numerosdeseguidores;
		private int numerosdepublicaciones;
		private Estado estadodelperfil;
		private boolean cuentaverificada;
		
	public void mostrarinformacion() {
		
		System.out.println("nombre de usuario: " + nombreusuario);
		System.out.println("nombre visible: "+ nombrevisible);
		System.out.println("biografia: " + biografia);
		System.out.println("pais o ciudad: " + pais );
		System.out.println("numero de seguidores" + numerosdeseguidores);
		System.out.println("numero de publicaciones: " + numerosdepublicaciones);
		System.out.println("estado" + estadodelperfil);
		System.out.println("cuenta verificada" + cuentaverificada);
		
	}
	public void añadirseguidores(int nºseguidores ) {
		numerosdeseguidores += nºseguidores;
	}
	public void cambiodeestado(Estado estado) {
		estadodelperfil = estado ;
		
	}
	public boolean  estadoactivo() {
		return estadodelperfil==Estado.COMPLETADO;
	}
	
	
}
}
