# Séance 1 - Réponses

## 1.1 Diagramme de classes

Diagramme : diagramme_classes.puml.

(a) **Composition Station-Borne, mais pas Borne-Vélo.** Une borne n'existe pas sans sa station (R1) : elle lui appartient, et si on supprime la station, ses bornes disparaissent avec elle. Le vélo, lui, a une vie propre : il quitte sa borne quand il est loué, il peut être chez le technicien ou se garer dans une autre station (R7, R9). Le lien Borne-Vélo est donc une simple association 0..1.

(b) **Deux associations vers Station plutôt qu'une de multiplicité 2.** Les deux stations ont un sens différent : on doit savoir laquelle est le départ et laquelle est l'arrivée. Elles ont aussi des multiplicités différentes : depart vaut 1, alors qu'arrivee vaut 0..1, car elle reste inconnue tant que le vélo n'est pas rendu (R5). Une association de multiplicité 2 perdrait ces deux informations, et les deux stations pourraient même être la même.

(c) **Attribut cout ou seulement calculerCout ?** Il faut garder les deux. calculerCout applique le tarif (R8). L'attribut cout mémorise le montant facturé quand le vélo est rendu. Ce montant ne doit plus changer, même si le tarif ou l'abonnement de l'usager change plus tard, et il sert de trace pour la facturation. L'attribut est 0..1, car il n'existe pas tant que la location est en cours.

## 1.2 Traduction à la main

Dossier java/ : Station.java, Borne.java et Location.java. Le corps des opérations est throw new UnsupportedOperationException("TODO").

## 1.3 Table de traduction

| Élément du diagramme | Code Java produit |
|---|---|
| Classe | public class X dans X.java, paquetage velocite, constructeur sans paramètre |
| Attribut | champ private, avec getX() et setX(...) |
| Type primitif | String → String, Integer → int, Real → double, Boolean → boolean, Date → LocalDate, DateTime → LocalDateTime |
| Énumération | public enum X { A, B, C } dans X.java |
| Association 0..1 | champ privé du type cible, avec getter et setter (null si absent), ex. Borne.velo |
| Association 1 | même code que 0..1, ex. Location.depart |
| Association 0..* | private List<X> role = new ArrayList<>(), avec getter et sans setter, ex. Usager.locations |
| Association 1..40 | même code que 0..*, ex. Station.bornes |
| Composition | même code qu'une association multivaluée |
| Opération | méthode public avec les paramètres et le type de retour traduits (sans retour → void) |
| Héritage | class B extends A (pas utilisé en S1, servira pour VeloElectrique en S4) |

**Informations du modèle que la traduction ne conserve pas :**
- les multiplicités : 1 et 0..1 donnent le même code (rien n'interdit null), et 1..40 ne limite pas la taille de la liste ;
- la composition : rien ne lie la vie de la borne à celle de la station ;
- les contraintes : numero unique dans la station, une borne avec au plus un vélo ;
- la cohérence des associations bidirectionnelles : Usager.locations et Location.usager sont deux champs indépendants, qu'il faut synchroniser à la main ;
- l'attribut optionnel cout [0..1] : un double ne peut pas valoir null, donc « inconnu » devient 0.0 ;
- le comportement : les opérations sont des signatures vides, le diagramme de classes ne dit pas ce qu'elles font.
