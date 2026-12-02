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


## 4.3 Générateur ou LLM ?

**Méthode.** LLM utilisé : Claude (Anthropic), interrogé deux fois dans deux sessions neuves, sans accès au projet ni aux tests. La demande était identique : le cahier des charges R1 à R13, les conventions imposées et nos 4 diagrammes (classes, états, séquence, activité). Le texte de la demande est dans ../velocite-llm/prompt.md, le code obtenu dans ../velocite-llm/run1 et run2. Les tests sont les mêmes 15 tests que pour le projet.

**Résultat brut.** Aucune des deux exécutions ne compile avec les tests : 3 erreurs, `cannot find symbol: method setDebut(LocalDate)` et `setFin(LocalDate)` sur Abonnement. Le LLM a suivi notre diagramme de classes, qui nomme les attributs dateDebut, dateFin et dateMiseEnService, alors que model.json et les tests utilisent debut, fin et miseEnService. Une fois ces accesseurs renommés à la main (copies run1-retouche et run2-retouche), les deux versions passent les 15 tests.

| Critère | Générateur | LLM |
|---|---|---|
| Nombre de tests passés sans retouche | 15/15 | 0/15 pour les deux exécutions (ne compile pas). 15/15 après avoir renommé 6 accesseurs |
| Respect des conventions imposées | Oui, garanti par les templates et vérifié par StructureTest | Partiel. Noms d'attributs pris dans le diagramme et non dans le modèle. Exécution 2 : cout de type Double au lieu de double. Ajouts non demandés : tauxRemplissage, nombreTranches, constantes, et une classe Regulateur dans l'exécution 2 |
| Deux exécutions donnent le même code | Oui, fichiers identiques (vérifié avec git status) | Non : 9 contre 10 fichiers, 606 contre 703 lignes, 7 fichiers sur 9 différents. R13 est codé par polymorphisme (supplementParTranche) dans un cas et par instanceof dans l'autre |
| Lien traçable entre un élément du modèle et une ligne de code | Oui. Chaque élément de model.json passe par un bloc de template et donne une ligne précise de XBase | Non. Les commentaires citent R1 à R13, mais aucun lien mécanique. Une partie du code ne correspond à aucun élément du modèle |
| Comportement correct pour des cas non testés (relecture) | Dépend du code manuel. Exemple : louer sur une borne vide lève une NullPointerException | Plus défensif (borne vide, location déjà terminée), mais les deux exécutions divergent : une location de 0 seconde coûte une tranche dans l'exécution 1 (minimum 1) et 0 € dans l'exécution 2. Aucune ne fait respecter les 1 à 40 bornes ni l'unicité du numéro, NB_BORNES_MAX est déclarée mais jamais utilisée |
| Effort pour intégrer une nouvelle exigence | Faible et localisé : un bloc dans model.json, puis régénération. Seul le métier s'écrit à la main (R12 = une méthode). Le code manuel est conservé (generation gap) | Élevé. Il faut redemander et obtenir un code entièrement différent, tout relire et tout retester, ou demander une modification ciblée sans garantie que le reste ne bouge pas |

**Conclusion.**
Le LLM produit vite un code complet et lisible, qui comprend même le comportement que le générateur ne sait pas écrire : gardes, effets, tarification, R12 et R13. Après une petite retouche, il passe tous nos tests. Mais il n'est ni reproductible ni traçable. Deux demandes identiques donnent deux codes différents, qui ne réagissent pas de la même façon aux cas limites. Il interprète la spécification (ici, il a privilégié le diagramme sur les conventions) et ajoute du code que personne n'a demandé. Le moindre écart de nom suffit à tout casser, ce qui oblige à relire l'intégralité du code à chaque génération.

Le générateur fait l'inverse. Il ne produit que la structure et le squelette du comportement, mais de façon déterministe, conforme aux conventions et traçable jusqu'au modèle. Faire évoluer le modèle ne coûte presque rien, et le patron generation gap protège le code manuel.

Nous confierions donc au générateur tout ce qui découle mécaniquement du modèle et doit rester stable dans le temps : classes, attributs, associations, machine à états. Nous confierions au LLM un code ponctuel ou exploratoire : un prototype, une première version du code métier, des cas de test, ou des templates à relire.

Les deux se combinent bien. Le générateur produit les classes XBase, puis le LLM propose le contenu des méthodes métier dans les classes manuelles de src/, sous le contrôle des tests et d'une relecture humaine. Le modèle reste la seule source de vérité. Le LLM peut aussi aider à écrire ou à compléter les templates du générateur : on profite alors de sa productivité une seule fois, et le déterminisme du générateur à chaque exécution.
