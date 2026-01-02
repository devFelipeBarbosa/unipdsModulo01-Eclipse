
public class MainClass {
	public static void main(String[] args) {
		MyInterface my;
		my = (msg) -> {
			System.out.println("Executando o método desta instância anônima. " + msg);
		};
		
		/*
		MyInterface my = new MyInterface() {
			public void metodo1() {

				System.out.println("Executando o método desta instância anônima");

			}
		};*/
		
		my.metodo1("Teste");
	}
}