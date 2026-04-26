package com.desafio.desafio1;

import com.desafio.desafio1.entities.Order;
import com.desafio.desafio1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Desafio1Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Desafio1Application.class, args);
	}

	@Autowired
	OrderService orderService;

	Order order1 = new Order(1034, 150.00, 20.0);
	Order order2 = new Order(2282, 800.00, 10.0);
	Order order3 = new Order(1309, 95.90, 0.0);

	@Override
	public void run(String... args) throws Exception {
		System.out.println("========= Exemplo 1 =========");
		System.out.println("Pedido código: " + order1.getCode());
		System.out.printf("Valor total: R$ %.2f%n", orderService.total(order1));

		System.out.println("========= Exemplo 2 =========");
		System.out.println("Pedido código: " + order2.getCode());
		System.out.printf("Valor total: R$ %.2f%n", orderService.total(order2));

		System.out.println("========= Exemplo 3 =========");
		System.out.println("Pedido código: " + order3.getCode());
		System.out.printf("Valor total: R$ %.2f%n", orderService.total(order3));
	}
}
