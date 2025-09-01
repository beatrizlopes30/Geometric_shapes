package model.entities;

public class Trinagulo extends Forma implements Calculos{
    private Double lado1;
    private Double lado2;

    public Trinagulo(String cor, String formato) {
        super(cor, formato);
    }

    public Double getLado3() {
        return lado3;
    }

    public void setLado3(Double lado3) {
        this.lado3 = lado3;
    }

    private Double lado3;

    public Trinagulo(String cor, String formato, Double lado1, Double lado2,Double lado3) {
        super(cor, formato);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public Double getLado1() {
        return lado1;
    }

    public void setLado1(Double lado1) {
        this.lado1 = lado1;
    }

    public Double getLado2() {
        return lado2;
    }

    public void setLado2(Double lado2) {
        this.lado2 = lado2;
    }


    @Override
    public Double calcularArea(Double lado1, Double lado2) {
        return (lado1 * lado2)/2;
    }

    @Override
    public Double calcularPerimetro(Double lado1, Double lado2, Double lado3) {
        return lado3+lado2+lado1;
    }
}
