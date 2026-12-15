# Patron Bridge (Pont)

## Intention
Découpler l'abstraction de son implémentation afin qu'elles puissent varier indépendamment.

## Participants
- **Abstraction (`Shape`)** : définit l'interface de haut niveau et maintient une référence vers l'implémentation (`Color`).
- **RefinedAbstraction (`Circle`, `Rectangle`, `Triangle`)** : étend l'abstraction.
- **Implementor (`Color`)** : interface commune des implémentations.
- **ConcreteImplementor (`RedColor`, `BlueColor`, `GreenColor`)** : implémentations concrètes.

## Exemple du cours
Formes géométriques (`Circle`, `Rectangle`) colorables (`RedColor`, `BlueColor`).
Le pont est la référence `protected Color color` dans `Shape`.

## Exemple modifié
Ajout de `Triangle` (nouvelle abstraction raffinée) et `GreenColor` (nouvelle implémentation) sans modifier les classes existantes, ce qui montre l'indépendance des deux hiérarchies.

## Analyse
Le Bridge convient car la forme et la couleur varient indépendamment. La composition évite l'explosion combinatoire de sous-classes et permet d'ajouter une forme ou une couleur sans impacter l'autre hiérarchie.
