package br.com.alura.ScreenMatch.principal;

import br.com.alura.ScreenMatch.models.DadosSerie;
import br.com.alura.ScreenMatch.service.ConsumoAPI;
import br.com.alura.ScreenMatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.JacksonModule;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}

	@Override
	public void run(String...args) throws Exception {
		String json = ConsumoAPI.obterDados("http://www.omdbapi.com/?t=gilmore+girls&apikey=88d2cf37");
		//System.out.println(json);
		ConverteDados conversor = new ConverteDados();
		DadosSerie serie = conversor.obterDados(json, DadosSerie.class);
		System.out.println(serie);
	}
}
