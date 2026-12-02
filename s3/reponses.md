# Séance 3 - Réponses

## 3.1 Machine à états du vélo

Diagramme : etats_velo.puml.

États : DISPONIBLE (état initial), LOUE, EN_PANNE, EN_REPARATION et REFORME (état final).
Les gardes sont usager.peutLouer() pour deverrouiller, et borne.estLibre() pour restituer et remettreEnService.
L'effet garer(borne) place le vélo sur la borne.

## 3.2 Compléter et générer la machine à états

(a) Les deux transitions manquantes, d'après R9 :
- EN_REPARATION -> DISPONIBLE sur remettreEnService(borne), avec la garde borneLibre et l'effet garer.
- EN_REPARATION -> REFORME sur reformer, quand le vélo n'est pas réparable.

(b) L'état du vélo est un champ etat de type EtatVelo. Cette énumération est générée à partir de la liste des états, et le champ est initialisé à DISPONIBLE.
Chaque événement devient une méthode publique de Velo. Dans cette méthode, chaque transition devient un if qui teste l'état de départ et la garde. Si la condition est vraie, on appelle l'effet, on change l'état, puis on sort de la méthode.
Si un événement arrive dans un état où il n'est pas prévu (ou si la garde est fausse), aucun if n'est vérifié : la méthode lève une IllegalStateException et l'état ne change pas. Par exemple, reformer() sur un vélo DISPONIBLE est refusé.
REFORME n'a aucune transition sortante, donc tous les événements y sont refusés. C'est bien un état final.

(c) Le modèle donne seulement le nom des gardes et des effets, pas ce qu'ils doivent faire. Pour écrire peutEtreDeverrouille, il faut connaître la règle métier R6 (abonnement valide et aucune location en cours) et savoir utiliser les autres classes. Cette information n'est pas dans le modèle. Le générateur crée donc des méthodes par défaut (return true ou une méthode vide), que l'on complète à la main.

## 3.3 Diagramme de séquence

Diagramme : sequence_louer.puml.
Le fragment alt sépare deux cas : l'usager a le droit de louer, ou il ne l'a pas. Dans le second cas, deverrouiller lève une exception et aucune location n'est créée.

## 3.4 Code métier et tests

Les méthodes estLibre, estValide, aLocationEnCours, peutLouer, ainsi que les gardes et l'effet de Velo, ont été écrites directement dans les fichiers générés.
Station.louer suit le diagramme de séquence : chaque message correspond à une ligne de code.
Le test abonnementExpireRefuse vérifie, avec assertThrows, que la location est refusée, puis que rien n'a changé : le vélo est toujours DISPONIBLE et sur la borne 1, et l'usager n'a pas de location en cours.

Résultat : 8 tests réussis (StructureTest, VeloEtatsTest et LouerVeloTest).

Remarque : le code métier est écrit dans src/. Si on relance le générateur, il est écrasé.

## 3.5 Diagramme d'activité (optionnel)

Diagramme : activite_reequilibrage.puml.
Il serait difficile d'en générer du code, car les actions sont des phrases (« retirer des vélos ») et pas des appels de méthodes précis. Les décisions dépendent d'informations extérieures au système (le trajet du camion, la durée de la tournée). Enfin, les partitions représentent des personnes (régulateur, chauffeur, atelier) et pas des objets du programme.

## Bonus

Station.restituer trouve la borne et appelle velo.restituer(borne) : le vélo repasse à DISPONIBLE et se gare sur la borne. Ensuite, elle remplit la fin, la station d'arrivée et le coût de la location.
calculerCout compte les tranches de 30 minutes entamées avec (duree + 29) / 30, puis enlève une tranche pour les abonnés mensuels et annuels.
TarificationTest passe : 12 tests réussis au total.
