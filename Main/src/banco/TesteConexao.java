package banco;

public class TesteConexao {

	public static void main(String[] args) {
		
        try 
        {   
			@SuppressWarnings("unused") // muito chato esse aviso 
			dbConnection conexao = new dbConnection();
			System.out.println("Conex�o ok");
			
        }
		catch (Exception e)	
		{	
			System.out.println("Conex�o n ok");
		}
		       
					
	}

}

