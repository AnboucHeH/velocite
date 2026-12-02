# Séance 4 - Réponses

## 4.1 Une nouvelle exigence

La classe VeloElectrique a été ajoutée au diagramme de classes (s4/diagramme_classes.puml) et à model.json, avec superclass Velo et l'attribut niveauBatterie.

Problème observé : après la régénération, git diff montre que tout le code écrit à la main en S3 a disparu (48 lignes supprimées dans 6 fichiers). Les méthodes louer, restituer, trouverBorne, estLibre, peutLouer, les gardes de Velo, etc. ont été remplacées par des throw TODO ou des return true.
Le générateur réécrit complètement les fichiers de src/. Comme le code manuel était dans les mêmes fichiers que le code généré, il est écrasé. On ne peut donc pas faire évoluer le modèle sans perdre son code. On l'a récupéré avec git restore src/.

## 4.2 Le patron generation gap

(a) Avec --gap, le générateur produit src-gen/XBase.java (abstraite, régénérée à chaque fois) et src/X.java (qui hérite de XBase, créée une seule fois). Le code de la S3 a été recopié dans les classes de src/, avec @Override. Comme les champs sont private dans XBase, il faut passer par les getters (getVelo() au lieu de velo, getDebut() au lieu de debut...).

(b) R12 est dans src/VeloElectrique.java : peutEtreDeverrouille est redéfinie et renvoie super.peutEtreDeverrouille(usager) && getNiveauBatterie() >= 20. On garde donc la règle R6 de Velo et on ajoute la condition sur la batterie.
R13 est dans Location.calculerCout : si le vélo est un VeloElectrique, on ajoute 0,50 € par tranche entamée, première comprise.

(c) Après une nouvelle génération, les fichiers de src/ sont "conserve" et git diff src/ n'affiche rien : le code manuel n'a pas bougé. Les 15 tests passent (dont VeloElectriqueTest et le bonus).

(d) VeloElectriqueBase hérite de Velo (la classe manuelle), et pas de VeloBase.
C'est indispensable pour R12 : super.peutEtreDeverrouille(usager) appelle alors la garde écrite à la main dans Velo, qui vérifie R6. Si VeloElectriqueBase héritait de VeloBase, super appellerait la garde générée, qui renvoie toujours true : on perdrait R6, et aussi l'effet garer. De plus, un VeloElectrique doit être un Velo pour pouvoir être posé sur une borne (setVelo(Velo)).
