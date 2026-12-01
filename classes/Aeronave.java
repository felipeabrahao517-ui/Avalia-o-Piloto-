package classes;
public class Aeronave {
    private String modelo;
    private String matricula;
    private String numeroSerie;
    private int capacidadePassageiros;

    public Aeronave() {
    }

    public Aeronave(String modelo, String matricula, String numeroSerie,int capacidadePassageiros) {
        this.modelo = modelo;
        this.matricula = matricula;
        this.numeroSerie = numeroSerie;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumeroserie() {
        return numeroSerie;  
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getNumeroSerie() {
        return numeroSerie;
    }
    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }
}
