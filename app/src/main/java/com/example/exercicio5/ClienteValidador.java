package com.example.exercicio5;

public class ClienteValidador {
    public static void validar(String nome, String tel) throws DadosInvalidosException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("O nome não pode ficar vazio!");
        }
        if (nome.trim().length() < 3) {
            throw new DadosInvalidosException("O nome deve ter no mínimo 3 caracteres!");
        }
        if (tel == null || !tel.matches("\\d{10,11}")) {
            throw new DadosInvalidosException("Telefone inválido! Digite 10 ou 11 números (com DDD).");
        }
    }
}