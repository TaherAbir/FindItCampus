# FindItCampus 🎓

## Présentation du projet

**FindItCampus** est une application de gestion des objets perdus et trouvés au sein d'un campus universitaire. Elle permet d'enregistrer les objets, de consulter la liste des déclarations et de supprimer les objets lorsque cela est nécessaire.

Ce projet a été réalisé dans le cadre des travaux pratiques sur les architectures orientées services et les systèmes répartis.

## Fonctionnalités

- Ajouter un objet perdu ou trouvé.
- Consulter la liste des objets déclarés.
- Supprimer un objet.
- Accéder aux fonctionnalités via une interface graphique.
- Exposer les opérations de gestion des objets avec un service REST.
- Exposer les opérations de gestion des objets avec un service SOAP.
- Stocker les données dans une base de données SQLite.
- Exporter les données vers un fichier XML.
- Rechercher les objets par statut avec XPath.
- Valider le fichier XML à l'aide d'un schéma XSD.

## Technologies utilisées

- Java
- Maven
- SQLite
- JAX-RS / Jersey pour le service REST
- JAX-WS pour le service SOAP
- Swing pour l'interface graphique
- XML, XPath et XSD
- IntelliJ IDEA

## Structure du projet

```text
FindItCampus/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── tn/univ/
        │       ├── model/
        │       ├── dao/
        │       ├── rest/
        │       ├── soap/
        │       ├── ui/
        │       ├── config/
        │       └── xml/
        └── resources/
            ├── objets.xml
            └── objets.xsd
```

## Exécution du projet

1. Ouvrir le projet dans IntelliJ IDEA.
2. Vérifier la configuration du JDK et les dépendances Maven.
3. Exécuter la classe `tn.univ.ui.FindItCampusUI` pour ouvrir l'interface graphique.
4. Exécuter `tn.univ.config.RestServer` pour démarrer le service REST.
5. Exécuter `tn.univ.soap.SoapServer` pour démarrer le service SOAP.
6. Exécuter `tn.univ.xml.TestXml` pour tester l'export XML, les recherches XPath et la validation XSD.

## Points d'accès des services

### REST

URL de base :

`http://localhost:8080/api/`

Liste des objets :

`http://localhost:8080/api/objets`

### SOAP

Adresse du service :

`http://localhost:8081/soap/objets`

WSDL :

`http://localhost:8081/soap/objets?wsdl`

## Base de données

Les informations sont enregistrées dans une base SQLite. Les opérations de gestion des objets sont réalisées à travers la classe `ObjetDAO`.

## Auteur

Projet universitaire réalisé dans le cadre des travaux pratiques sur les services et systèmes répartis.
