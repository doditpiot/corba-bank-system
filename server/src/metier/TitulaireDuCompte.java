package metier;

import java.io.Serializable;

public class TitulaireDuCompte implements Serializable {

	private int code;
	private String nom;
	private String prenom;
	private String dateDeNaissance;
	private String adresse;
	private String numeroDeTel;

	public TitulaireDuCompte(int code, String nom, String prenom, String dateDeNaissance, String adresse,
			String numeroDeTel) {
		this.code = code;
		this.nom = nom;
		this.prenom = prenom;
		this.dateDeNaissance = dateDeNaissance;
		this.adresse = adresse;
		this.numeroDeTel = numeroDeTel;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getDateDeNaissance() {
		return dateDeNaissance;
	}

	public void setDateDeNaissance(String dateDeNaissance) {
		this.dateDeNaissance = dateDeNaissance;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getNumeroDeTel() {
		return numeroDeTel;
	}

	public void setNumeroDeTel(String numeroDeTel) {
		this.numeroDeTel = numeroDeTel;
	}

}
