

# Présentation du projet

## Introduction

Dans le cadre de ce projet personnel, j'ai entrepris de développer une application de gestion et de suivi de la prise de médicaments à l'aide d'un pilulier intelligent (*Smart Pill Box*).

Le suivi régulier d'un traitement médicamenteux est essentiel pour garantir son efficacité. Cependant, respecter les horaires de prise prescrits peut parfois être difficile, notamment lorsque le traitement comporte plusieurs médicaments ou des horaires différents selon les jours de la semaine.

L'objectif de ce projet est de concevoir un système intelligent permettant de faciliter le suivi des prises médicamenteuses, de rappeler à l'utilisateur ses horaires de traitement et de suivre le déroulement des prises.

L'application, développée en Java, repose notamment sur l'utilisation d'un automate déterministe permettant de contrôler et de valider les séquences de réponses de l'utilisateur. Elle intègre également un mécanisme de configuration des horaires de prise, une gestion des médicaments associés à chaque journée ainsi qu'un système d'enregistrement de l'historique des prises et d'une interface graphique qui permet d'fficher l'etat du pililuer (medicaments ou pas au cours de la semaine).

À travers ce projet, je souhaite mettre en pratique mes connaissances en programmation orientée objet, en structures de données , en Automate et language et surtout à la mise en place d'Agorithmes, tout en développant une solution informatique répondant à un besoin concret du quotidien.
Grâce à la structure orientée objet de l'application, il serait possible de  la faire évoluer en plusiers version

## Perspectives d'évolution 
### Perspectives 1
Cette premiere version constitue une premiere ètape dans la conception de versions plus avancée du pilulier .
Il est envisageable à terme de passer d'un medicament par jours actuellement à trois prises par jours ,d 'etendre à des automates non deterministes grace à la modularité du project ect ...
### Perspective 2
Ce projet constitue une première étape dans la conception d'un pilulier intelligent. Bien que la version actuelle soit principalement développée sous forme logicielle en Java, j'envisage à terme de lui donner une dimension matérielle en intégrant une carte Arduino.

L'objectif serait de concevoir un véritable pilulier automatisé capable d'interagir physiquement avec l'utilisateur. Cette évolution pourrait notamment permettre :
- **La gestion physique des compartiments** : associer chaque compartiment du pilulier à un jour ou à un horaire de prise.
- **Les rappels automatisés** : utiliser des signaux lumineux ou sonores pour avertir l'utilisateur lorsqu'il est temps de prendre son traitement.
- **La détection des prises** : intégrer des capteurs permettant de détecter l'ouverture des compartiments et de suivre leur utilisation.
- **La communication entre Java et Arduino** : établir une communication entre l'application Java et la carte Arduino afin de synchroniser les informations et les événements du pilulier.

Cette partie matérielle n'a pas encore été réalisée. Sa mise en œuvre nécessiterait d'approfondir mes connaissances en électronique. Il s'agit donc d'une perspective d'évolution que je souhaite explorer progressivement, au fur et à mesure de l'acquisition de nouvelles compétences.

À terme, mon ambition est de faire évoluer ce projet d'une application de gestion logicielle vers un véritable objet connecté, associant programmation, électronique et automatisation.


##  Concepts informatiques et technologies mobilisés

- **Java :** programmation orientée objet.
- **Automates déterministes (DFA) :** reconnaissance et validation de séquences de réponses.
- **Collections Java :** utilisation de Map, HashMap et LinkedHashMap.
- **API Date/Time :** gestion des jours et des horaires avec LocalDateTime et DayOfWeek.
- **Gestion des fichiers :** lecture et écriture de données persistantes.
- **Gestion des exceptions :** traitement des erreurs d'entrée/sortie.
- **Conception modulaire :** séparation des responsabilités entre les différentes classes du projet.

##  Fonctionnalités et caractéristiques

###  Gestion hebdomadaire du pilulier
- Organisation des médicaments sur un cycle hebdomadaire de 7 jours.
- Configuration des horaires de prise pour chaque jour.
- Association des médicaments à leurs créneaux de prise.
- Identification automatique du jour et de l'heure de prise.

###  Gestion des prises médicamenteuses
- Vérification de la correspondance entre l'heure actuelle et l'heure programmée.
- Détection des prises anticipées et des retards.
- Interaction avec l'utilisateur pour confirmer la prise du traitement.
- Mise en place de rappels en cas de non-confirmation.

###  Persistance et historique
- Enregistrement des prises déclarées dans un fichier externe.
- Lecture et récupération de l'historique au démarrage.
- Conservation des informations pendant le cycle hebdomadaire.
- Prévention des doubles déclarations de prise.

# utilisation




## 1. Récupération du projet

Cloner le dépôt GitHub :

```bash
git clone <URL_DU_DEPOT>
cd <NOM_DU_PROJET>
```
https://github.com/Farmatasow/PilBox.git
## 2. Compilation


Compiler les sources Java :

```bash
javac -sourcepath src -cp ".:lib/json-20260814.jar" src/PilulierMain.java -d classes
```

*Adapter le chemin du fichier principal à l'organisation réelle du projet.*

## 3. Exécution

Lancer l'application :

```bash
java -classpath classes:lib/json-20260814.jar PilulierMain

```

## 4. Génération de la Javadoc

Générer la documentation technique à partir des commentaires Javadoc :

```bash
javadoc -d docs -sourcepath src src/PilulierMain.java
```

La documentation HTML sera générée dans le répertoire `docs/`.

## 5. Création du fichier JAR

Créer un fichier JAR contenant les classes compilées :

```bash
jar --create --file Pilulier.jar --main-class PilulierMain -C bin .
```

## 6. Exécution du fichier JAR

Lancer directement l'application à partir du fichier JAR :

```bash
java -jar Pilulier.jar
```