import java.util.concurrent.CompletableFuture;

public class MainClass {
	public static void main(String[] args) throws Exception {
		final int resultado1[] = new int[1];
		final int resultado2[] = new int[1];
		
		//Runnable

		Runnable r1 = () -> {
			System.out.println("Estou na Thread 1");
			dormir(1000);
			resultado1[0] = 10;
		};
		
		Runnable r2 = () -> {
			System.out.println("Estou na Thread 2");
			dormir(1000);
			resultado2[0] = 20;
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		//CompletableFuture
		
		CompletableFuture<Integer> fut1 = CompletableFuture.supplyAsync(() ->{
			System.out.println("Estou na CompletableFuture 1");
			dormir(1000);
			return 10;
		});
		
		CompletableFuture<Integer> fut2 = CompletableFuture.supplyAsync(() ->{
			System.out.println("Estou na CompletableFuture 2");
			dormir(1000);
			return 20;
		});
		
		CompletableFuture<Integer> resultadoFinal = fut1.thenCombine(fut2, Integer::sum);
		
		System.out.println("Resultado = " + (resultado1[0] + resultado2[0]));
		
		resultadoFinal.thenAccept(soma -> System.out.println("Resultado CompletableFuture = " + soma));
		resultadoFinal.join();
		
		
	}

	public static void dormir(int tempo) {
		try {
			Thread.sleep(tempo);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}
