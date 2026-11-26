package corbaServer;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.BanqueImpl;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueServer {
    public static void main(String[] args) {
        try {

            ORB orb = ORB.init(args, null);

            // b. Récupérer le RootPOA et activer le POAManager
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();
            Hashtable<String, Object> env = new Hashtable<>();
            env.put("java.naming.corba.orb", orb);
            Context ctx = new InitialContext(env);
            BanqueImpl servant = new BanqueImpl();
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(servant);
            ctx.rebind("BK", ref);
            System.out.println("Serveur prêt, en attente des clients...");

            // f. Attendre les requêtes
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}