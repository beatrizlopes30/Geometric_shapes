package application;

import model.entities.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o formato?");
        String formato = sc.nextLine();
        if (formato.equals("triangulo".toLowerCase()));{
            System.out.println("Qual a cor?");
            String cor = sc.nextLine();
            System.out.println("Quais os lados que você quer calcular?");
            System.out.println("Lado 1:");
            Double lado1 = sc.nextDouble();
            System.out.println("Lado 2:");
            Double lado2 = sc.nextDouble();
            System.out.println("Lado 3:");
            Double lado3 = sc.nextDouble();
            Trinagulo tri = new Trinagulo(cor,formato,lado1,lado2,lado3);
            Double area = tri.calcularArea(lado2,lado1);
            Double perimetro = tri.calcularPerimetro(lado2,lado1,lado3);
            System.out.println("A área é: " + area + "O perímetro é " + perimetro);
        }
    }
}