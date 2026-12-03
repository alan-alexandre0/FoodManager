package br.edu.poo.m0011.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import br.edu.poo.m0011.model.Endereco;

public class ViaCepService {


    public Endereco consultarCEP(String cep) {

        cep = cep.replace("-", "").trim();

        if (!cep.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido! Digite os 8 números.");
        }

        try {
            HttpClient client = HttpClient.newHttpClient();

            String url = "https://viacep.com.br/ws/" + cep + "/json/";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            Gson gson = new Gson();

            Endereco endereco = gson.fromJson(response.body(), Endereco.class);

            if (endereco.getCep() == null) {
                throw new IllegalArgumentException("CEP não encontrado!");
            }

            return endereco;

        } catch (IOException e) {
            throw new RuntimeException("Erro ao consultar o CEP: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Consulta de CEP interrompida.", e);
        }
    }

}
