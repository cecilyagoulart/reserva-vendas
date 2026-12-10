package controllers;

import play.mvc.Controller;
import java.util.List;

import models.Perfil;
import models.Users;
import play.data.validation.Valid;
import play.libs.Crypto;
import play.mvc.Controller;
import play.mvc.With;
import security.Administrador;
import security.Seguranca;

@With(Seguranca.class)
@Administrador
public class Usuarios extends Controller{
	
		public static void listar() {
			List<Users> usuarios = Users.findAll();
			render(usuarios);
		}
		public static void form(Long id) {
			Users usuario;
			if (id != null) {
				usuario = Users.findById(id);
			} else {
				usuario = new Users();
			}
			render(usuario);
		}

		public static void salvar( Users usuario, String senhaNova) {
			Users original = null;
			if (usuario.id != null) {
				original = Users.findById(usuario.id);
			}

			// login não pode repetir
			Users outro = Users.find("login = ?1", usuario.login).first();
			if (outro != null && (original == null || !outro.id.equals(original.id))) {
				validation.addError("usuario.login", "Esse login já está em uso");
			}

			// senha obrigatória ao criar; ao editar, em branco mantém a atual
			if (original == null) {
				if (senhaNova == null || senhaNova.length() < 6) {
					validation.addError("senhaNova", "A senha deve ter pelo menos 6 caracteres");
				}
			} else if (senhaNova != null && !senhaNova.isEmpty() && senhaNova.length() < 6) {
				validation.addError("senhaNova", "A senha deve ter pelo menos 6 caracteres");
			}

			if (validation.hasErrors()) {
				params.flash();
				validation.keep();
				render("Usuarios/form.html", usuario);
			}

			usuario.perfil = Perfil.OPERADOR;
			if (original != null) {
				usuario.perfil = original.perfil;
				if (senhaNova == null || senhaNova.isEmpty()) {
					usuario.senha = original.senha;
				} else {
					usuario.senha = Crypto.passwordHash(senhaNova);
				}
			} else {
				usuario.senha = Crypto.passwordHash(senhaNova);
			}

			usuario.save();
			flash.success("Usuário salvo!");
			listar();
		}
		public static void remover(Long id) {
			Users usuario = Users.findById(id);
			if (usuario != null && !usuario.login.equals(session.get("usuarioLogado"))) {
				usuario.delete();
				flash.success("Usuário removido!");
			} else {
				flash.error("Você não pode remover a si mesmo.");
			}
			listar();
		}
	}

