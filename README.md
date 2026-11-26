# TP 6 : Service Banque en CORBA


## Objectif

Implémenter une application distribuée client-serveur en Java avec le middleware CORBA pour la gestion de comptes bancaires. Le serveur gère les comptes (code, solde) et expose les opérations suivantes :

créer un compte avec une somme initiale
verser une somme sur un compte
retirer une somme d'un compte
consulter un compte
consulter la liste de tous les comptes
convertir un montant d'Euro (€) en Dinar Tunisien (DT)



## Développement du serveur
 Création du projet TP6_CorbaBanque_Server

Synthèse : Le fichier IDL définit le contrat du service indépendamment du langage. idlj génère les stubs, skeletons (POA), helpers et holders. Le servant implémente le code métier, et le serveur l'enregistre dans le service de nommage.

 ## Développement du client

Création du projet TP6_CorbaBanque_Client.

Synthèse : Le client manipule l'objet distant via le stub comme s'il était local. CORBA gère la communication réseau de façon transparente.

## Exécution de l'application

L'ordre de lancement est important.

 ### 1. Lancer l'annuaire (Naming Service)tnameserv

![tnameserv](images/1-tnameserv.png)

### 2. Lancer le serveur

Exécution de BanqueServer.

 ![Serveur](images/2-serveur.png)

### 3.Lancer le client

Exécution de BanqueClient.

 ![Client](images/3-client.png)




## Conclusion

Ce TP m'a permis de mettre en œuvre une application répartie avec CORBA : définition d'une interface IDL, génération du code avec idlj, implémentation d'un servant, enregistrement dans le service de nommage via JNDI, puis invocation distante depuis un client à l'aide d'un stub.