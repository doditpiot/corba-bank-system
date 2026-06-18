package service;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import javax.naming.Context;
import javax.naming.InitialContext;

import MonModl.MaBanque;
import MonModl.MaBanqueHelper;


public class Client extends Thread{
	static Scanner inpt = new Scanner(System.in);
	static long code;
	static String login;
	static String motDePasse;
	static String err = "";
	static int val = 0;

	
	public void run(){
		try{
		Context context = new InitialContext();
		Object ref = context.lookup("iiop://localhost:900/myIntrf");
		MaBanque ai = MaBanqueHelper.narrow((org.omg.CORBA.Object)ref);
		myFirstMenu(ai);
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	


	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		new Client().start();
		

	}	

	public static void myFirstMenu(MaBanque stub)  {
		boolean quitterPrgrm = false;

		do {

			int Choix;
			do {
				System.out.println("*********************************************************************");
				System.out.println("*Bienvenue dans la plateforme, que souhaitez vous faire            :*");
				System.out.println("*1.Creer un compte                                                  *");
				System.out.println("*2.Se connecter                                                     *");
				System.out.println("*3.Convertir une monnaie                                            *");
				System.out.println("*4.Faire un virement                                                *");
				System.out.println("*5.Quitter le programme                                             *");
				System.out.println("*********************************************************************");
				Choix = inpt.nextInt();
				inpt.nextLine();
				switch (Choix) {

				case 1:
					double mont = 0;
					do {
						Scanner inputmontat = new Scanner(System.in);
						err = "";
						System.out.println("Entrer le montant de votre compte : ");
						try {
							mont = inputmontat.nextDouble();
							if (mont < 200) {
								System.out.println("Montant trop faible, mettez plus !!");
							}
						} catch (InputMismatchException e) {
							err = "Erreur format invalide";
							System.out.println(err);
						}
					} while ((err == "Erreur format invalide") || (mont < 200));

					stub.creationDeCompte(mont);
					myFirstMenu(stub);

					break;

				case 2:
					do {
						System.out.println("Entrer votre numero de compte : ");
						code = inpt.nextLong();
						inpt.nextLine();
						System.out.println("Entrer votre login : ");
						login = inpt.nextLine();
						System.out.println("Entrer votre mot de passe : ");
						motDePasse = inpt.nextLine();

						if (stub.connection(code, login, motDePasse) == false) {
							System.out.println("Erreur infos erroné ou compte inexistant");
						}
					} while (stub.connection(code, login, motDePasse) == false);

					if (stub.connection(code, login, motDePasse) == true) {
						sndMenu(stub, code, login, motDePasse);
					}

					break;

				case 3:
					double montant;
					System.out.println(
							"--------------------La conversion de monnaie : -------------------------------------------");
					conversionMenu(stub);
					break;

				case 4:
					double mont2 = 0;
					do {
						System.out.println("Entrer le montant : ");
						mont2 = inpt.nextDouble();
						inpt.nextLine();

						if (mont2 <= 0) {
							System.out.println("Erreur montant negatif ou nul");
						}
					} while (mont2 <= 0);

					System.out.println("Entrer le code de la personne qui va envoyer : ");
					long source = inpt.nextLong();
					inpt.nextLine();

					System.out.println("Entrer le code du destinataire : ");
					long dest = inpt.nextLong();
					inpt.nextLine();

					stub.virer(mont2, source, dest);
					retourMenu(stub);
					break;

				case 5:
					quitterPrgrm = true;
					break;

				default:
					System.out.println("Erreur de choix");
				}
			} while ((Choix < 1) || (Choix > 5));
		} while (quitterPrgrm == false);
	}

	public static void sndMenu(MaBanque stub, long code, String login, String motDePasse)  {
		int Choix;
		do {
			System.out.println("*********************************************************");
			System.out.println("*Bienvenue sur votre compte, que souhaitez-vous faire :  ");
			System.out.println("******************************************************   ");
			System.out.println("*1.Consulter votre compte                               *");
			System.out.println("*2.Mettre a jour votre compte                           *");
			System.out.println("*3.Faire un virement                                    *");
			System.out.println("*4.Consulter votre historique                           *");
			System.out.println("*5.Supprimer votre compte                               *");
			System.out.println("*6.Deconnecter                                          *");
			System.out.println("*********************************************************");

			Choix = inpt.nextInt();
			inpt.nextLine();
			switch (Choix) {

			case 1:
				System.out.println("Vous avez choisi de consulter votre compte");
				System.out.println(stub.consultationDeCompte(code));
				retourMenuPrinc(stub, code, login, motDePasse);
				break;

			case 2:
				thrdMenu(stub, code, login, motDePasse);
				break;

			case 3:
				double mont = 0;
				do {
					System.out.println("Entrer le montant : ");
					mont = inpt.nextDouble();
					inpt.nextLine();
					if (mont <= 0) {
						System.out.println("Erreur montant negatif ou nul");
					}
				} while (mont <= 0);
				System.out.println("Entrer le code du destinataire : ");
				long dest = inpt.nextLong();
				inpt.nextLine();

				stub.virer(mont, code, dest);
				retourMenuPrinc(stub, code, login, motDePasse);
				break;

			case 4:
				System.out.println("-------------------------Votre historique :---------------------------");
//				for (String i : stub.historique(code)) {
//					System.out.println(i);
//				}

                ArrayList<String> malist = new ArrayList<String>();
                for(int i = 0 ; i < stub.historique(code).length; i++){
                	malist.add(stub.historique(code)[i]);
                }
                for(String i : malist){
                	System.out.println(i);
                }
                
				retourMenuPrinc(stub, code, login, motDePasse);
				break;

			case 5:
				System.out.println("vous voulez vraiment supprimer votre compte ?(O/N) ");
				char ansr = inpt.nextLine().charAt(0);
				do {
					if ((ansr == 'o') || (ansr == 'O')) {
						stub.supprimerCompte(code);
						myFirstMenu(stub);
					} else if ((ansr == 'n') || (ansr == 'N')) {
						myFirstMenu(stub);
					}
				} while ((ansr != 'o') && (ansr != 'O') && (ansr != 'n') && (ansr != 'N'));
				break;

			case 6:
				myFirstMenu(stub);
				break;

			default:
				System.out.println("erreur");
			}
		} while ((Choix < 1) || (Choix > 6));
	}

	public static void thrdMenu(MaBanque stub, long code, String login, String motDePasseb)  {
		int Choix;
		do {
			System.out.println("*********************************************************");
			System.out.println("*Que souhaitez-vous faire :                             *");
			System.out.println("****************************                            *");
			System.out.println("*1.Crediter                                             *");
			System.out.println("*2.Debiter                                              *");
			System.out.println("*3.Changer votre adresse                                *");
			System.out.println("*4.Changer votre numero de telephone                    *");
			System.out.println("*5.Changer votre nom d'utilisateur                      *");
			System.out.println("*6.Changer votre mot de passe                           *");
			System.out.println("*7.Revenir en arriere                                   *");
			System.out.println("*********************************************************");
			double mont;
			String mystr;
			Choix = inpt.nextInt();
			inpt.nextLine();
			switch (Choix) {

			case 1:
				do {
					System.out.println("Entrer le montant");
					mont = inpt.nextDouble();
					if (mont <= 0) {
						System.out.println("Erreur montant negatif ou nul");
					}
				} while (mont <= 0);
				inpt.nextLine();
				stub.crediter(code, mont);
				System.out.println("Votre compte a été crediter de : " + mont);
				retourMenuPrinc2(stub, code, login, motDePasse);
				break;

			case 2:
				do {
					System.out.println("Entrer le montant");
					mont = inpt.nextDouble();
					if (mont <= 0) {
						System.out.println("Erreur montant negatif ou nul");
					}
				} while (mont <= 0);
				inpt.nextLine();
				stub.debiter(code, mont);
				System.out.println("Votre compte a été débiter de : " + mont);
				retourMenuPrinc2(stub, code, login, motDePasse);
				break;

			case 3:
				System.out.println("Entrer votre nouvelle adresses");
				String nvladrs = inpt.nextLine();
				if (nvladrs.length() < 4) {
					System.out.println("Adresse trop courte");
					do {
						System.out.println("Entrer votre nouvelle adresses");
						nvladrs = inpt.nextLine();
					} while (nvladrs.length() < 4);
				}
				stub.nouvelleAdresse(code, nvladrs);
				System.out.println("Vous avez modifier votre adresse en : " + nvladrs);
				retourMenuPrinc2(stub, code, login, motDePasse);

				break;
			case 4:
				String newNumber = "";
				do {
					Scanner inputNumber = new Scanner(System.in);
					err = "";
					int numero = 0;
					System.out.println("Entrer votre nouveau numero de telephone");
					try {
						numero = inputNumber.nextInt();
						newNumber = "0" + Integer.toString(numero);
						if (newNumber.length() != 10) {
							System.out.println("numero trop court ou trop long reesseayer..");
						}
					} catch (InputMismatchException e) {
						err = "Erreur format invalide";
						System.out.println(err);
					}
				} while ((err == "Erreur format invalide") || (newNumber.length() != 10));
				stub.numeroDeTel(code, newNumber);
				System.out.println("Vous avez changer votre numero en :" + newNumber);
				retourMenuPrinc2(stub, code, login, motDePasse);
				break;
				
			case 5:
				System.out.println("Entrer votre nouveau nom d'utilisateur");
				String newUsernm;
				newUsernm = inpt.nextLine();
				if (newUsernm.length() <= 7) {
					System.out.println("nom d'utilisateur trop courte");
					do {
						System.out.println("Entrer votre nouveau nom d'utilisateur");
						newUsernm = inpt.nextLine();
					} while (newUsernm.length() <= 7);
				}
				stub.changerUserName(code, newUsernm);
				System.out.println("Vous avez modifier votre adresse en : " + newUsernm);
				retourMenuPrinc2(stub, code, newUsernm, motDePasse);
				
			case 6:
				System.out.println("Entrer votre nouveau mot de passe");
				String passWrd;
				passWrd = inpt.nextLine();
				if (passWrd.length() <= 7) {
					System.out.println("mot de passe trop court");
					do {
						System.out.println("Entrer votre nouveau mot de passe");
						passWrd = inpt.nextLine();
					} while (passWrd.length() <= 7);
				}
				stub.changerPassWord(code, passWrd);
				System.out.println("Vous avez modifier votre mot de passe en : " + passWrd);
				retourMenuPrinc2(stub, code, login, passWrd);


			case 7:
				sndMenu(stub, code, login, motDePasse);

			default:
				System.out.println("erreur");
			}
		} while ((Choix < 1) || (Choix > 7));
	}

	public static void retourMenuPrinc2(MaBanque stub, long code, String login, String motDePasse)
			 {
		int backmnu;
		do {
			System.out.println("Si vous souhaitez revenir au menu principal taper 1." + " "
					+ "si vous souhaitez revenir au menu secondaire taper 2."
					+ " si vous souhaitez revenir en arriere taper 3");
			backmnu = inpt.nextInt();
			inpt.nextLine();
			if (backmnu == 1) {
				myFirstMenu(stub);
			} else if (backmnu == 2) {
				sndMenu(stub, code, login, motDePasse);
			} else if (backmnu == 3) {
				thrdMenu(stub, code, login, motDePasse);
			} else {
				System.out.println("erreur");
			}
		} while ((backmnu != 1) && (backmnu != 2) && (backmnu != 3));
	}

	public static void retourMenu(MaBanque stub)  {
		System.out.println("si vous souhaitez revenir au menu principal taper ?(O/N)");
		char backMenu = inpt.nextLine().charAt(0);
		if ((backMenu == 'o') || (backMenu == 'O')) {
			myFirstMenu(stub);
		}
	}

	public static void retourMenuPrinc(MaBanque stub, long code, String login, String motDePasse)
			 {
		int backmnu;
		do {
			System.out.println("Si vous souhaitez revenir au menu principal taper 1." + " "
					+ "si vous souhaitez revenir au menu secondaire taper 2.");
			backmnu = inpt.nextInt();
			inpt.nextLine();
			if (backmnu == 1) {
				myFirstMenu(stub);
			} else if (backmnu == 2) {
				sndMenu(stub, code, login, motDePasse);
			} else {
				System.out.println("erreur");
			}
		} while ((backmnu != 1) && (backmnu != 2));
	}

	public static void conversionMenu(MaBanque stub)  {
		int choix;
		do {
			System.out.println("Choisisez la monnaie d'echange voulu : ");
			System.out.println("1.Euro");
			System.out.println("2.Dollar");
			System.out.println("3.Livre");
			System.out.println("4.Yen");
			System.out.println("5.Lira");
			System.out.println("7.Revenir au menu");
			choix = inpt.nextInt();
			inpt.nextLine();

			switch (choix) {

			case 1:
				System.out.println("Entrer le montant : ");
				double montant = inpt.nextDouble();
				System.out.println(
						"la valeur de " + montant + " Dinar en euro est " + stub.conversionMonnaie(montant, 1) + "€");
				break;
			case 2:
				System.out.println("Entrer le montant : ");
				montant = inpt.nextDouble();
				System.out.println(
						"la valeur de " + montant + " Dinar en dollar est " + stub.conversionMonnaie(montant, 2) + "$");
				break;

			case 3:
				System.out.println("Entrer le montant : ");
				montant = inpt.nextDouble();
				System.out.println("la valeur de " + montant + " Dinar en sterling est "
						+ stub.conversionMonnaie(montant, 3) + "£");
				break;
			case 4:
				System.out.println("Entrer le montant : ");
				montant = inpt.nextDouble();
				System.out.println(
						"la valeur de " + montant + " Dinar en yen est " + stub.conversionMonnaie(montant, 4) + "¥");
				break;
			case 5:
				System.out.println("Entrer le montant : ");
				montant = inpt.nextDouble();
				System.out.println(
						"la valeur de " + montant + " Dinar en lira est " + stub.conversionMonnaie(montant, 5) + "₺");
				break;

			case 7:
				myFirstMenu(stub);
				break;
			default:
				System.out.println("Erreur entrer une valeur comprise entre 1 et 7");
			}

		} while ((choix < 1) || (choix > 7));
	}


}
