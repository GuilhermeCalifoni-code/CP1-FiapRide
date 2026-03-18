package br.com.fiapride.main;

import br.com.fiapride.model.veiculos;

public class principal {

    public static void main(String[] args) {

        System.out.println("--- Sistema FiapRide ---\n");
        veiculos v1 = new veiculos("Carlos", "ABC-1234");

        System.out.println(">>> Tentativa de Abastecimento:");
        v1.abastecer(50);

        System.out.println("\n>>> Tentativa de Viagem Longa:");
        v1.consumir(100);

        System.out.println("\n>>> Tentativa de Viagem Curta:");
        v1.consumir(20);

        System.out.println("\n--- Status Atualizado do Veículo ---");
        System.out.println("Dono: " + v1.getDono() + " | Placa: " + v1.getPlaca() + " | Gasolina: " + v1.getGasolina() + "L");
    }
}