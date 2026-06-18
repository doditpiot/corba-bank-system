package metier;

import java.io.Serializable;
import java.util.List;
import java.util.Random;
import java.util.ArrayList;

public class Compte implements Serializable {

	final private long numeroDeCompte;
	private String nomDutilisateur;
	private String motDePasse;
	private String typeDeCompte;
	private double solde;
	private TitulaireDuCompte personne;
	private ArrayList<String> historique = new ArrayList<String>();;

	Random rdm;

	public Compte(long numeroDeCompte, String typeDeCompte, double solde, TitulaireDuCompte personne) {
		this.numeroDeCompte = numeroDeCompte;
		this.personne = personne;
		this.typeDeCompte = typeDeCompte;
		this.setSolde(solde);
		this.setPersonne(personne);

	}

	public Compte(long numeroDeCompte) {
		this.numeroDeCompte = numeroDeCompte;
	}

	public long getnumeroDeCompte() {
		return this.numeroDeCompte;
	}
	
	public long setnumeroDeCompte(long num) {
		return this.numeroDeCompte;
	}

	public String getPersonne() {
		return "Votre nom : " + personne.getNom() + " \nVotre prenom : " + personne.getPrenom() + " \nVotre adresse : "
				+ personne.getAdresse() + " \nVotre Date de naissance: " + personne.getDateDeNaissance()
				+ " \nVotre numero de telephone: " + personne.getNumeroDeTel();
	}

	public TitulaireDuCompte getPErsonne() {
		return this.personne;
	}

	public void setPersonne(TitulaireDuCompte personne) {
		this.personne = personne;
	}

	public double getSolde() {
		return solde;
	}

	public void setSolde(double solde) {
		this.solde = solde;
	}

	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}

	public String getMotDePasse() {
		return this.motDePasse;
	}

	public String getNomDutilisateur() {
		return nomDutilisateur;
	}

	public void setNomDutilisateur(String nomDutilisateur) {
		this.nomDutilisateur = nomDutilisateur;
	}

	public String getTypeDeCompte() {
		return typeDeCompte;
	}

	public void setTypeDeCompte(String typeDeCompte) {
		this.typeDeCompte = typeDeCompte;
	}

	public ArrayList<String> getHistorique() {
		return this.historique;
	}

	public void setHistorique(ArrayList<String> historique) {
		this.historique = historique;
	}

}
