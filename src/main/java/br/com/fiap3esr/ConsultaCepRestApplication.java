package br.com.fiap3esr;

import br.com.fiap3esr.model.Endereco;
import br.com.fiap3esr.service.ViaCEPService;

import java.util.Scanner;

public class ConsultaCepRestApplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o CEP: ");
        String cep = sc.next();

        Endereco endereco = ViaCEPService.getEndereco(cep);
        System.out.println(endereco);

    }

}
