package models;

import java.time.LocalDate;

public class Estudiante {

	private String codigo;
	private String nombres;
	private String apellidos;
	private String gmail;
	private LocalDate fechaNacimiento;
	private String carrera;
	private double promedioAcumulado;
	private int semestreActual;


	public Estudiante(String codigo, String nombres, String apellidos, String gmail, LocalDate fechaNacimiento,
			String carrera, double promedioAcumulado, int semestreActual) {
		
		this.codigo = codigo;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.gmail = gmail;
		this.fechaNacimiento = fechaNacimiento;
		this.carrera = carrera;
		this.promedioAcumulado = promedioAcumulado;
		this.semestreActual = semestreActual;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public String getGmail() {
		return gmail;
	}
	public void setGmail(String gmail) {
		this.gmail = gmail;
	}
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getCarrera() {
		return carrera;
	}
	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}
	public double getPromedioAcumulado() {
		return promedioAcumulado;
	}
	public void setPromedioAcumulado(double promedioAcumulado) {
		this.promedioAcumulado = promedioAcumulado;
	}
	public int getSemestreActual() {
		return semestreActual;
	}
	public void setSemestreActual(int semestreActual) {
		this.semestreActual = semestreActual;
	}

}
