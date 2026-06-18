package test;

import javax.naming.Context;
import javax.naming.InitialContext;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.ThreadPolicy;
import org.omg.PortableServer.ThreadPolicyValue;;
public class Serveur extends Thread{
	
	
	public Serveur(String[] args){
		try {
		ORB orb = ORB.init(args,null);
	    POA poa =   POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
	    poa.the_POAManager().activate();
	    Context context = new InitialContext();
	    MaBanqueImpl myIntrf= new MaBanqueImpl(); 
	    context.rebind("iiop://localhost:900/myIntrf",poa.servant_to_reference(myIntrf));
	    System.out.println("le serveur est en cours d'execution....");
	    while(true){
	    	orb.run();
	    }
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}

public static void main(String [] args){
	// TODO Auto-generated method stub
new Serveur(args).start();

}




}

