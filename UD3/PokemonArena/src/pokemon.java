
public class pokemon {

	private String nombre;
	private int psMaximos;
	private int ps;
	private int ataque;
	private int defensa;

	public pokemon(String nombre, int psMaximos, int ataque, int defensa) {
			this.nombre = nombre;
			this.psMaximos = psMaximos;
			this.ps = psMaximos;
			this.ataque = ataque;
			this.defensa = defensa;
		}

	public String getNombre() {
		return nombre;
	}

	public int getPs() {
		return ps;
	}

	public int getPsMaximos() {
		return psMaximos;
	}

	public int getAtaque() {
		return ataque;
	}

	public int getDefensa() {
		return defensa;
	}

	public void recibirDanio(int cantidad) {
		ps -= cantidad;
		if (ps < 0)
			ps = 0;
	}

	public void curar(int cantidad) {
		ps += cantidad;
		if (ps > psMaximos)
			ps = psMaximos;
	}

	public boolean estaDebilitado() {
		return ps == 0;
	}
}
