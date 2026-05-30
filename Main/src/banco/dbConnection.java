package banco;

import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbConnection {
	
	private String host;
	private String port;
	private String schema;
	private String user;
	private String password;
	
	private static Connection connection = null;
	
	public dbConnection(String host, String port, String schema, String user, String password) {
		this.setHost(host);
		this.setPort(port);
		this.setSchema(schema);
		this.setUser(user);
		this.setPassword(password);
		this.doConnection();
	}
	
	//define os valores para conexão no banco de dados
	public dbConnection() {
	    this.setHost("localhost");
	    this.setPort("3306"); // <--- AQUI: Mudei de "" para "3306"
	    this.setSchema("estacionamento_db");
	    this.setUser("root");
	    this.setPassword("");
	    this.doConnection();
	}
	
	private void doConnection() {
		String timezone = "&useTimezone=true&serverTimezone=UTC";// use o &useTimezone=true&serverTimezone=UTC para n�o ter problemas de data;
		String url = "jdbc:mysql://"+this.host+":"+port+"/"+this.schema+"?user="+this.user+"&password="+this.password+timezone;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").getConstructor().newInstance();
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			dbConnection.connection = DriverManager.getConnection(url);
		}catch (InstantiationException e){
			e.printStackTrace();
		} catch (IllegalAccessException e){
			e.printStackTrace();
		} catch (ClassNotFoundException e){
			e.printStackTrace();
		} catch (SQLException e){
			e.printStackTrace();
		}catch (IllegalArgumentException e){
			e.printStackTrace();
		} catch (InvocationTargetException e){
			e.printStackTrace();
		} catch (NoSuchMethodException e){
			e.printStackTrace();
		} catch (SecurityException e){
			e.printStackTrace();
		}
	}
	

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getSchema() {
		return schema;
	}

	public void setSchema(String schema) {
		this.schema = schema;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public static Connection getConnection() {
	    if (connection == null) {
	        new dbConnection();
	    }
		return connection;
	}

	public static void setConnection(Connection connection) {
		dbConnection.connection = connection;
	}
	
}
