import java.time.LocalDate;
import java.time.Period;

public class PerfilMedico {

    private String primerNombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int añoNacimiento;
    private double altura;
    private double peso;

    public PerfilMedico(String primerNombre, String apellido, String sexo, int diaNacimiento, int mesNacimiento, int añoNacimiento,
                        double altura, double peso) {
        this.primerNombre     = primerNombre;
        this.apellido         = apellido;
        this.sexo             = sexo;
        this.diaNacimiento    = diaNacimiento;
        this.mesNacimiento    = mesNacimiento;
        this.añoNacimiento   = añoNacimiento;
        this.altura           = altura;
        this.peso             = peso;
    }

    public void setPrimerNombre(String primerNombre){
        this.primerNombre = primerNombre;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public void setSexo(String sexo){
        this.sexo = sexo;
    }

    public void setDiaNacimiento(int dia){
        this.diaNacimiento = dia;
    }

    public void setMesNacimiento(int mes){
        this.mesNacimiento = mes;
    }

    public void setAñoNacimiento(int año){
        this.añoNacimiento = año;
    }

    public void setAltura(double altura){
        this.altura = altura;
    }

    public void setPeso(double peso){
        this.peso = peso;
    }

    public String getPrimerNombre()   {
        return primerNombre;
    }

    public String getApellido()       {
        return apellido;
    }

    public String getSexo()           {
        return sexo;
    }

    public int    getDiaNacimiento()  {
        return diaNacimiento;
    }

    public int    getMesNacimiento()  {
        return mesNacimiento;
    }

    public int    getAñoNacimiento() {
        return añoNacimiento;
    }

    public double getAltura()         {
        return altura;
    }

    public double getPeso()           {
        return peso;
    }

    public int calcularEdad() {
        LocalDate fechaNacimiento = LocalDate.of(añoNacimiento, mesNacimiento, diaNacimiento);
        LocalDate hoy = LocalDate.now();
        return Period.between(fechaNacimiento, hoy).getYears();
    }

    public int calcularFrecuenciaCardiacaMaxima() {
        return 220 - calcularEdad();
    }

    public double[] calcularRangoFrecuenciaCardiaca() {
        int fcMaxima = calcularFrecuenciaCardiacaMaxima();
        return new double[]{ 0.50 * fcMaxima, 0.85 * fcMaxima };
    }

    public double calcularBMI() {
        double alturaMetros = altura / 100.0;
        return peso / (alturaMetros * alturaMetros);
    }


    public String categoriaBMI() {
        double bmi = calcularBMI();
        if (bmi < 18.5)       return "Bajo peso";
        else if (bmi < 25.0)  return "Normal";
        else if (bmi < 30.0)  return "Sobrepeso";
        else                  return "Obeso";
    }

    @Override
    public String toString() {
        return String.format(
                "Nombre        : %s %s%n" +
                        "Sexo          : %s%n" +
                        "Fecha de nac. : %02d/%02d/%04d%n" +
                        "Altura        : %.1f cm%n" +
                        "Peso          : %.1f kg",
                primerNombre, apellido,
                sexo,
                diaNacimiento, mesNacimiento, añoNacimiento,
                altura, peso
        );
    }
}