# **Cinetrack** 

#### Pour la Configuration de connexion :
- Recuperer le pom.xml , Lance le pour qu'il recupere les dependances.
- Recuperer le dossier test dans le src , puis (clique droit : choisir Mark Directory, selectionner Test sources Root(Si vous etes sur IntelJ))

#### Pour l'ajout du salle
- Il faut creer dans le base de donnees le tables Sceance.

### Pour l'affichage du salle
- Il est necessaire que cette existe dans l'affichage des liste <TableView prefHeight="364.0" prefWidth="335.0" BorderPane.alignment="CENTER" fx:id="tableau_salle">
- On a utiliser une nouvelle chose dans Controlleur "ObservableList", Il faut se documenter sur cette nouvelle notion.
- D'aprés le derniere mis a jour de 29/11/2026 à 00h l'emplacement de GestionSalle.fxml est encore ressources/view/GestionSalle.fxml
### Pour la modification du salle
- 30/11/2026 Il fonctionne, mais il y a encore les gestion d'exception à améliorer.
- Ce qui est nouveau : ModificationSalle.fxml et ModificationSalleControlleur.java
- A revoir et ameliorer ModificationSalle.fxml, ModificationSalleControlleur.java, SalleService,SalleController

### Pour l'Ajout reservation
- Date : 29/12/2026 
- Fonctionnement envisagé : On choisi le client puis les place à réserver et les tarifs approprié, Et il aura une interface de validation des réservations