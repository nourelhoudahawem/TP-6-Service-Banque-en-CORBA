package corbaClient;

import corbaBanque.*;
import javax.naming.Context;
import javax.naming.InitialContext;

public class BanqueClient {
    public static void main(String[] args) {
        try {

            Context ctx = new InitialContext();
            org.omg.CORBA.Object obj = (org.omg.CORBA.Object) ctx.lookup("BK");
            IBanqueRemote stub = IBanqueRemoteHelper.narrow(obj);
            stub.creerCompte(new Compte(1, 1000f));
            stub.creerCompte(new Compte(2, 500f));
            System.out.println("Comptes 1 et 2 créés");

            stub.verser(200f, 1);
            System.out.println("Versement de 200 sur le compte 1");

            stub.retirer(100f, 2);
            System.out.println("Retrait de 100 du compte 2");

            Compte c = stub.getCompte(1);
            System.out.println("Compte " + c.code + " : solde = " + c.solde);

            System.out.println("--- Liste des comptes ---");
            for (Compte cpt : stub.getComptes()) {
                System.out.println("Compte " + cpt.code + " : solde = " + cpt.solde);
            }

            System.out.println("100 EUR = " + stub.conversion(100f) + " DT");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
