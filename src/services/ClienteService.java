package services;

import java.util.ArrayList;
import java.util.List;

import entities.Cliente;

public class ClienteService {
	
	private List<Cliente> clientes = new ArrayList<>();
	
	public void cadastrar (Cliente cliente) {
		clientes.add(cliente);
	}
	
	public List<Cliente> listar(){
		return clientes;
	}

}
