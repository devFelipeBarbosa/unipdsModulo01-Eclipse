import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainClass {
	public static void main(String[] args) {
		List<Veiculo> lista = new ArrayList<>() {{
			add(new Veiculo("Corsa", "Cinza", 25000, 1998, 160));
			add(new Veiculo("Corola", "Prata", 70000, 2020, 200));
			add(new Veiculo("Corola", "Preto", 100000, 2025, 210));
			add(new Veiculo("X1", "Branco", 250000, 2023, 250));
			add(new Veiculo("GLA200", "Prata", 300000, 2025, 280));
		}};
		

		List<Veiculo> ordenada = lista.stream()
									  .sorted(Comparator.comparing(Veiculo::getMarca).reversed())
									  .collect(Collectors.toList());
		System.out.println(ordenada);
		
		List<Veiculo> corolas = lista.stream()
									 .filter(v -> v.getMarca().equalsIgnoreCase("corola"))
									 .toList();
		System.out.println(corolas);
		
		double precoMedio = lista.stream()
				                 .mapToDouble(Veiculo::getPreco)
				                 .average()
				                 .orElse(0.0);
		
		System.out.println("Preço Médio = " + precoMedio);
		
		double maximo = lista.stream()
				             .mapToDouble(Veiculo::getPreco)
				             .max().orElse(0.0);
		
		System.out.println("Preco máximo = " + maximo);
		
		double minimo = lista.stream()
	             .mapToDouble(Veiculo::getPreco)
	             .min().orElse(0.0);
		
		System.out.println("Preco máximo = " + minimo);
		
		double mediaDosCorolas = lista.stream()
				                      .filter(v-> v.getMarca().equalsIgnoreCase("corola"))
				                      .mapToDouble(Veiculo::getPreco)
				                      .average()
				                      .orElse(0.0);
		
		System.out.println("Média dos Corolas = " + mediaDosCorolas);
		
		
		List<Veiculo> listaCorola = lista.stream()
				                         .filter(v -> v.getMarca().equalsIgnoreCase("corola"))
				                         .map(v -> converterParaMaiusculo(v))
				                         .toList();
		System.out.println(listaCorola);
		

	}
	
	public static Veiculo converterParaMaiusculo (Veiculo v) {
		return new Veiculo (v.getMarca().toUpperCase(),
				            v.getCor().toUpperCase(),
				            v.getPreco(),
				            v.getAno(),
				            v.getVelMaxima());
		
	}

}
