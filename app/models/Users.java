package models;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import play.data.validation.MinSize;
import play.data.validation.Required;
import play.db.jpa.Model;
import play.libs.Crypto;

@Entity
public class Users extends Model{

	@Required
	public String nome;

	@Required
	public String login;

	@Required
	@MinSize(value = 6, message = "A senha deve ter pelo menos 6 caracteres")
	public String senha;
	
	@Enumerated(EnumType.STRING)
	public Perfil perfil;

	public static Users autenticar(String login, String senha) {
		if (senha == null) {
			return null;
		}
		String senhaCriptografada = Crypto.passwordHash(senha);
		Users user = Users.find("login = ?1 and senha = ?2", login, senhaCriptografada).first();
		return user;
	}
}