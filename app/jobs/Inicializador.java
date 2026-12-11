package jobs;

import models.Perfil;
import models.Produto;
import models.Users;
import play.jobs.Job;
import play.jobs.OnApplicationStart;
import java.util.List;
import play.libs.Crypto;

@OnApplicationStart
public class Inicializador extends Job {

	@Override
	public void doJob() throws Exception {
		// Converte senhas antigas (texto puro) para criptografadas.
		// Uma senha criptografada tem 32 caracteres, então só mexe nas que não têm.
		List<Users> todos = Users.findAll();
		for (Users u : todos) {
			if (u.senha != null && u.senha.length() != 32) {
				u.senha = Crypto.passwordHash(u.senha);
				u.save();
			}
		}

		if (Users.count() != 0) {
			return;
		}

		Users admin = new Users();
		admin.nome = "Administrador";
		admin.login = "admin";
		admin.senha = Crypto.passwordHash("admin123");
		admin.perfil = Perfil.ADMIN;
		admin.save();

		Users operador = new Users();
		operador.nome = "Operador de Vendas";
		operador.login = "operador";
		operador.senha = Crypto.passwordHash("op123");
		operador.perfil = Perfil.OPERADOR;
		operador.save();

		Produto p1 = new Produto();
		p1.nomeProduto = "Dindin de Pudim";
		p1.preco = 5.50;
		p1.estoque = 20;
		p1.save();

		Produto p2 = new Produto();
		p2.nomeProduto = "Brownie";
		p2.preco = 5.00;
		p2.estoque = 15;
		p2.save();

		System.out.println("Inicializador executado com sucesso!");
	}
}