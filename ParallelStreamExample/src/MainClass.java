import java.util.List;

public class MainClass {
	
	public static void main(String[] args) {
		List<Integer> lista = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
		
		
// 		Stream Normal		
/*		Long ini, fim;
		ini = System.currentTimeMillis();
	    Integer soma = lista.stream().mapToInt(n -> operacaoQueDemora(n)) 
				                     .sum();
		fim = System.currentTimeMillis();		
*/     
//		Stream paralelo
		
		Long ini, fim;
		ini = System.currentTimeMillis();
		Integer soma = lista.parallelStream().mapToInt(n -> operacaoQueDemora(n)) 
				                             .sum();
		fim = System.currentTimeMillis();	
		
		System.out.println("Demorou :" + (fim-ini) + "ms");
		
		
	}
	
	public static Integer operacaoQueDemora (Integer n) {
		try {
			Thread.sleep(500);
		} catch(Exception ex){
			
		}
		return n*2;	
		
	}

}
