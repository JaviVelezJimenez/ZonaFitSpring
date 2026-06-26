package gm.zona_fit;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.ClienteServicio;
import gm.zona_fit.servicio.IClienteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner {

	@Autowired
	private IClienteServicio clienteServicio;

	private static final Logger logger = LoggerFactory.getLogger(ZonaFitApplication.class);
	String nl = System.lineSeparator();
	public static void main(String[] args) {
		logger.info("Iniciando la aplicacion");
		// Levantar la fabrica de spring
		SpringApplication.run(ZonaFitApplication.class, args);
		logger.info("Aplicacion finalizada!!");
	}

	@Override
	public void run(String... args) throws Exception {
		ZonaFitApp();
	}

	private void ZonaFitApp(){
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir){
			try {
				var opcion = mostrarMenu(consola);
				salir = ejecutarOpciones(consola, opcion);
				logger.info(nl);
			} catch (Exception e) {
				logger.info("Error al ejecutar las opciones: " + e.getMessage());
			}
		}
	}

	private int mostrarMenu(Scanner consola){
		logger.info("""
				\n*** Aplicacion Zona Fit (GYM) ***
				1. Listar Clientes
				2. Buscar Cliente
				3. Agregar CLiente
				4. Modificar Cliente
				5. Eliminar CLiente
				6. Salir
				Elije una opcion:\s""");
		return Integer.parseInt(consola.nextLine());
	}

	private boolean ejecutarOpciones(Scanner consola, int opcion){
		var salir = false;
		switch (opcion){
			case 1 -> {// Listar clientes
				logger.info(nl +" --- Lista de clientes --- "+ nl);
				List<Cliente> clientes = clienteServicio.listarCliente();
				clientes.forEach(cliente -> logger.info(cliente.toString() +nl));
			}
			case 2 ->{// Buscar cliente
				logger.info(nl + " --- Buscar Cliente por Id --- " +nl);
				logger.info(nl+"Introduce Id: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null)
					logger.info("Cliente encontrado: " + cliente + nl);
				else
					logger.info("Cliente no encontrado: " + cliente +nl);
			}
			case 3 -> {// Agregar cliente
				logger.info(nl+ " --- Agregar Cliente --- " +nl);
				logger.info(nl+"Introduce nombre: "+nl);
				var nombre = consola.nextLine();
				logger.info(nl+"Introduce el apellido: "+nl);
				var apellido = consola.nextLine();
				logger.info(nl+"Introduce membresia: "+nl);
				var membresia = Integer.parseInt(consola.nextLine());
				var nuevoCliente = new Cliente();
				nuevoCliente.setNombre(nombre);
				nuevoCliente.setApellido(apellido);
				nuevoCliente.setMembresia(membresia);
				clienteServicio.guardarCliente(nuevoCliente);
				logger.info("Cliente agregado: " + nuevoCliente + nl);
			}
			case 4 -> {// Modificar Cliente
				logger.info(nl+" --- Modificar Cliente ---"+ nl);
				logger.info(nl+"Introduce Id del cliente al que modificar: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null){
					logger.info(nl+"Nombre: ");
					var nombre = consola.nextLine();
					logger.info(nl+"Apellido: ");
					var apellido = consola.nextLine();
					logger.info(nl+"Membresia: ");
					var membresia = Integer.parseInt(consola.nextLine());
					cliente.setNombre(nombre);
					cliente.setApellido(apellido);
					cliente.setMembresia(membresia);
					clienteServicio.guardarCliente(cliente);
					logger.info(nl+"Cliente modificado: "+cliente+nl);
				}
				else{
					logger.info(nl+"Cliente no encontrado con id: "+ idCliente +nl);
				}


			}
			case 5 -> {//Eliminar cliente
				logger.info(nl+" --- Eliminar Cliente ---" +nl);
				logger.info("Introduce el id del cliente que desea eliminar: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null){
					logger.info(nl+"Cliente eliminado: " + cliente);
					clienteServicio.eliminarCliente(cliente);
				}
				else {
					logger.info(nl+"Cliente no encontrado con id: " +idCliente + nl);
				}
			}
			case 6 -> {//Salir
				logger.info(nl+"Hasta pronto!!"+nl);
				salir = true;
			}
			default -> logger.info(nl+"La opcion que selecciono no esta disponible"+nl);
		}


		return salir;
	}
}
