package test;

import MonModl.MaBanquePOA;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.InputMismatchException;

import java.util.Scanner;

import metier.Compte;
import metier.TitulaireDuCompte;

public class MaBanqueImpl extends MaBanquePOA {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	Scanner input = new Scanner(System.in);

	Compte monCompte;

	Hashtable<Long, Compte> tab;
	Date date;
	SimpleDateFormat s = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//	String[] matab;

	private static final DateTimeFormatter PARSE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/uuuu");

	// Hashtable<String,String> tab2 = new Hashtable<>();

	protected MaBanqueImpl() throws RemoteException {
		super();
		// TODO Auto-generated constructor stub
		tab = new Hashtable<Long, Compte>();

		// tab2 = new Hashtable<String,Compte>();

		// list = new ArrayList<String> ();
	}

	@Override
	public synchronized double conversionMonnaie(double mt, int choix) {
		// TODO Auto-generated method stub
		double valRetour = 0;
		do {
			switch (choix) {
			case 1:
				valRetour = mt / 145.12;

				break;

			case 2:
				valRetour = mt / 138.00;

				break;

			case 3:
				valRetour = mt / 168.85;
				break;
			case 4:
				valRetour = mt / 1.01;
				break;
			case 5:
				valRetour = mt / 7.37;
				break;

			default:
				System.out.println("Erreur entrer une valeur comprise entre 1 et 5");
			}
		} while ((choix < 1) || (choix > 5));
		return valRetour;
	}

	@Override
	public synchronized void creationDeCompte(double somme) {
		String err = "";

		long max = 999_999_999_999_999_999l;
		long min = 100_100_100_100_100_100l;
		long nmbre = (long) (Math.random() * (max - min + 1) + min);

		System.out.println("Vous etes sur le point de creer votre compte.");

		int code = (int) ((Math.random() * ((999_999_99) - (100_100_10) + 1)) + 100_100_10);
		String nom = "";
		String prenom = "";
		String dateDeNaissance = "";
		String adresse = "";
		String numeroDeTel = "";
		String nomDutilisateur = "";
		String password = "";

		String[] coordonnés = { nom, prenom, dateDeNaissance, adresse, numeroDeTel };
		String[] coordonnés2 = { "nom ", "prenom ", "date de Naissance(JJ/MM/AAAA) ", "Adresse ", "Numero de Tel " };
		System.out.println("Veuillez entrer vos coordonnées pour la creation de votre compte : ");
		for (int i = 0, j = 0; i < coordonnés.length; i++, j++) {

			if (i == 1) {
				System.out.println("Entrer votre " + coordonnés2[j]);
				coordonnés[i] = input.nextLine();
				if (coordonnés[i].equals(coordonnés[0])) {
					System.out.println("le nom et prenom sont equivalents réessayer");
					do {
						System.out.println("Entrer votre " + coordonnés2[j]);
						coordonnés[i] = input.nextLine();
					} while (coordonnés[i].equals(coordonnés[0]));
				}
			}

			else if (i == 2) {
				do {
					err = "";
					try {
						System.out.println("Entrer votre " + coordonnés2[j]);
						coordonnés[i] = input.nextLine();
						try {
							LocalDate.parse(coordonnés[i], PARSE_FORMATTER);
						} catch (DateTimeParseException dt) {
							err = "la date est invalide réessayer..";
							System.out.println(err);
						}
					} finally {
					}
				} while (err.equals("la date est invalide réessayer.."));

			} else if (i == 3) {
				System.out.println("Entrer votre " + coordonnés2[j]);
				coordonnés[i] = input.nextLine();
				if (coordonnés[i].length() < 4) {
					System.out.println("Adresse trop courte");
					do {
						System.out.println("Entrer votre " + coordonnés2[j]);
						coordonnés[i] = input.nextLine();
					} while (coordonnés[i].length() < 4);
				}
			}

			else if (i == 4) {
				do {
					Scanner inputNumber = new Scanner(System.in);
					err = "";
					int numero = 0;
					System.out.println("Entrer votre " + coordonnés2[j]);
					try {
						numero = inputNumber.nextInt();
						coordonnés[i] = "0" + Integer.toString(numero);
						if (coordonnés[i].length() != 10) {
							System.out.println("numero trop court ou trop long reesseayer..");
						}
					} catch (InputMismatchException e) {
						err = "Erreur format invalide";
						System.out.println(err);
					}
				} while ((err == "Erreur format invalide") || (coordonnés[i].length() != 10));
			}

			else {
				System.out.println("Entrer votre " + coordonnés2[j]);
				coordonnés[i] = input.nextLine();
			}

		}

		System.out.println();

		TitulaireDuCompte prs = new TitulaireDuCompte(code, coordonnés[0], coordonnés[1], coordonnés[2], coordonnés[3],
				coordonnés[4]);
		String type;
		do {
			System.out.println("Entrer votre type de compte : (1. courant /2. épargne/3. titre/4. terme)");
			type = input.nextLine();
			if (!type.equals("courant") && !type.equals("épargne") && !type.equals("titre") && !type.equals("terme")) {
				System.out.println("Type de compte inexistant.. resseayer");
			} else {
				monCompte = new Compte(nmbre, type, somme, prs);
			}
		} while (!type.equals("courant") && !type.equals("épargne") && !type.equals("titre") && !type.equals("terme"));

		do {
			System.out.println("Choisissez votre nom d'utilisateur : ");
			nomDutilisateur = input.nextLine();

			if (nomDutilisateur.length() <= 7) {
				System.out.println("nom d'utilisateur trop court, réessayer");
			}
		} while (nomDutilisateur.length() <= 7);
		monCompte.setNomDutilisateur(nomDutilisateur);

		do {
			System.out.println("Choisissez un mot de passe : ");
			password = input.nextLine();
			if (password.length() <= 7) {
				System.out.println("mot de passe trop court, réessayer");
			}
			if (password.equals(nomDutilisateur)) {
				System.out.println("Veuillez a choisir un mot de passe different du nom d'utilisateur..");
			}
		} while ((password.length() <= 7) || (password.equals(nomDutilisateur)));

		monCompte.setMotDePasse(password);

		if (!tab.containsKey(monCompte.getnumeroDeCompte())) {
			tab.put(monCompte.getnumeroDeCompte(), monCompte);
		} else {
			do {
				nmbre = (long) (Math.random() * (max - min + 1) + min);
				monCompte.setnumeroDeCompte(nmbre);
			} while (tab.containsKey(monCompte.getnumeroDeCompte()));
		}

		if (!tab.containsKey(monCompte.getnumeroDeCompte())) {
			tab.put(monCompte.getnumeroDeCompte(), monCompte);
		}

		System.out.println("votre compte a été creer avec succées !");
		System.out.println("Vos coordonnées : " + tab.get(nmbre).getPersonne());
		System.out.println("Voici votre type de compte : " + tab.get(nmbre).getTypeDeCompte());
		System.out.println("Voici votre solde : " + tab.get(nmbre).getSolde());
		System.out.println("Voici votre numero de compte : " + tab.get(nmbre).getnumeroDeCompte());

		char rep;
		do {
			System.out.println(
					"Veuillez a enregistrer le numero au dessus qui permettera d'identifié votre compte et anisi de pouvoir vous connecter..");
			System.out.println("l'avez vous fait?(O/N)");
			rep = input.nextLine().charAt(0);

			if ((rep == 'o') || (rep == 'O')) {
				System.out.println("Vous pouvez a present vous connecter..");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} else if ((rep == 'n') || (rep == 'N')) {
				do {
					System.out.println(
							"Veuillez l'enregistrer voici votre nuemro : " + tab.get(nmbre).getnumeroDeCompte());
					System.out.println("l'avez vous fait maintenant?(O/N)");
					rep = input.nextLine().charAt(0);
					if ((rep == 'o') || (rep == 'O')) {
						if ((rep == 'o') || (rep == 'O')) {
							System.out.println("Vous pouvez a present vous connecter..");
							try {
								Thread.sleep(2000);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
					}
				} while ((rep == 'n') || (rep == 'N'));
			}
		} while ((rep != 'o') && (rep != 'O') && (rep != 'n') && (rep != 'N'));

		// TODO Auto-generated method stub
	}

	@Override
	public synchronized boolean connection(long code, String login, String motDePasse) {

		if (!tab.containsKey(code)) {
			System.out.println("Compte inexistant");
			return false;
		} else if ((tab.containsKey(code)) && (!(tab.get(code).getMotDePasse()).equals(motDePasse))) {
			System.out.println("Mot de passe incorrect");
			return false;
		} else {
			System.out.println("Bienvenue dans votre compte ..");
			return true;
		}
		// TODO Auto-generated method stub
	}

	@Override
	public synchronized void crediter(long code, double somme) {
		// TODO Auto-generated method stub
		double sm = (tab.get(code)).getSolde() + somme;
		(tab.get(code)).setSolde(sm);
		date = new Date();
		String historique = "Vous avez crediter un motant de : " + somme + " le : " + s.format(date);
		((tab.get(code)).getHistorique()).add(historique);

	}

	@Override
	public synchronized String consultationDeCompte(long code) {
		// TODO Auto-generated method stub
		String cpte = tab.get(code).getPersonne() + "\n" + "Votre nom d'utilisateur : "
				+ tab.get(code).getNomDutilisateur() + "\n" + "Votre type de compte : "
				+ tab.get(code).getTypeDeCompte() + "\n" + "Votre solde : " + tab.get(code).getSolde() + "\n"
				+ "Votre numero de compte : " + tab.get(code).getnumeroDeCompte() + "\n" + "Votre identifiant : "
				+ tab.get(code).getPErsonne().getCode();
		return cpte;
	}

	@Override
	public synchronized void debiter(long code, double somme) {
		// TODO Auto-generated method stub
		if ((tab.get(code)).getSolde() - somme >= 0) {

			double sm = (tab.get(code)).getSolde() - somme;
			(tab.get(code)).setSolde(sm);
			date = new Date();
			String historique = "Vous avez debiter un motant de : " + somme + " le : " + s.format(date);
			((tab.get(code)).getHistorique()).add(historique);

		} else {
			System.out.println("Impossible a debiter...");
		}
	}

	@Override
	public synchronized void virer(double montant, long source, long dest) {
		// TODO Auto-generated method stub
		if (!tab.containsKey(source)) {
			System.out.println("Erreur compte source inexistant");
		} else if (!tab.containsKey(dest)) {
			System.out.println("Erreur destinataire inexistant");
		} else {
			date = new Date();
			debiter(tab.get(source).getnumeroDeCompte(), montant);
			crediter(tab.get(dest).getnumeroDeCompte(), montant);

			String historique = "Vous avez envoyer un motant de : " + montant + " a "
					+ tab.get(dest).getNomDutilisateur() + " le : " + s.format(date);

			tab.get(source).getHistorique().add(historique);

			String historique2 = "Vous avez reçu un motant de : " + montant + " de la part de "
					+ tab.get(source).getNomDutilisateur() + " le : " + s.format(date);
			tab.get(dest).getHistorique().add(historique2);

			System.out.println(tab.get(source).getNomDutilisateur() + " a envoyer " + montant + " a "
					+ tab.get(dest).getNomDutilisateur());
		}
	}

	@Override
	public synchronized void nouvelleAdresse(long login, String adresse) {
		// TODO Auto-generated method stub
		tab.get(login).getPErsonne().setAdresse(adresse);
		date = new Date();
		String historique = "Vous avez changer votre adresse en : " + adresse + " le : " + s.format(date);

		((tab.get(login)).getHistorique()).add(historique);

	}

	@Override
	public synchronized void numeroDeTel(long login, String numeroDeTel) {
		// TODO Auto-generated method stub

		tab.get(login).getPErsonne().setNumeroDeTel(numeroDeTel);

		date = new Date();
		String historique = "Vous avez changer votre numero de telephone en en : " + numeroDeTel + " le : "
				+ s.format(date);

		((tab.get(login)).getHistorique()).add(historique);
	}

	public ArrayList<String> historique1(long login)  {
		return tab.get(login).getHistorique();
	}

	@Override
	public synchronized void supprimerCompte(long login) {
		// TODO Auto-generated method stub
		tab.remove(login);
	}

	@Override
	public synchronized String[] historique(long login)  {
		// TODO Auto-generated method stub
		
		//matab = (String[]) tab.get(login).getHistorique().toArray();

		return tab.get(login).getHistorique().toArray(new String[0]);
	}

	@Override
	public synchronized void changerUserName(long login, String userName) {
		// TODO Auto-generated method stub
		tab.get(login).setNomDutilisateur(userName);

		date = new Date();
		String historique = "Vous avez changer votre login en : " + userName + " le : " + s.format(date);

		((tab.get(login)).getHistorique()).add(historique);

	}

	@Override
	public synchronized void changerPassWord(long login, String password) {
		// TODO Auto-generated method stub
		tab.get(login).setMotDePasse(password);

		date = new Date();
		String historique = "Vous avez changer votre mot de passe le : " + s.format(date);

		((tab.get(login)).getHistorique()).add(historique);

	}

}
