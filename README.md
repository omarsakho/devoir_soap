# Projet SOAP Maven - Gestion des Secteurs et Classes

Ce projet est un **service SOAP** développé en Java EE et Maven, pour gérer des secteurs et des classes (écoles/universités).

---

##  Technologies utilisées

- Java 17
- Jakarta EE / JAX-WS (SOAP)
- Hibernate ORM
- MySQL
- Maven
- Tomcat 10

---

## Installation et exécution

    Cloner le projet :

    git remote add origin https://github.com/omarsakho/devoir_soap.git

##  Lancer le projet

1. Configurer la base de données dans `database.properties`.
2. Compiler le projet Maven :

Déployer le WAR sur Tomcat (soap.war).

Accéder aux services SOAP via :

    http://localhost:8080/soap/services/SectorWebService?wsdl
    
    http://localhost:8080/soap/services/ClassWebService?wsdl

Lister tous les secteurs

    <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:ser="http://service.webservice.soap.samanecorporation.com/">
    <soapenv:Header/>
    <soapenv:Body>
    <ser:allSectors/>
    </soapenv:Body>
    </soapenv:Envelope>

Ajout d’un secteur via Postman:

URL : http://localhost:8080/soap_war/sectorWebService

Méthode : POST

Header : Content-Type: text/xml

Body (raw XML) exemple :

    <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:ser="http://service.webservice.soap.samanecorporation.com/">
    <soapenv:Header/>
    <soapenv:Body>
    <ser:saveSector>
    <sector>
    <id></id>
    <name>Informatique</name>
    </sector>
    </ser:saveSector>
    </soapenv:Body>
    </soapenv:Envelope>

Ajout d’une classe via Postman:

URL : http://localhost:8080/soap_war/classWebService

Méthode : POST

Header : Content-Type: text/xml

Body (raw XML) exemple :

    <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:ser="http://service.webservice.soap.samanecorporation.com/">
    <soapenv:Header/>
    <soapenv:Body>
    <ser:saveClass>
    <class>
    <name>Programmation Java</name>
    <sectorId>1</sectorId>
    </class>
    </ser:saveClass>
    </soapenv:Body>
    </soapenv:Envelope>

Lister toutes les classes

    <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:ser="http://service.webservice.soap.samanecorporation.com/">
    <soapenv:Header/>
    <soapenv:Body>
    <ser:allClasses/>
    </soapenv:Body>
    </soapenv:Envelope>

![1.png](1.png)
![2.png](2.png)
![3.png](3.png)
![4.png](4.png)
![5.png](5.png)
![6.png](6.png)
![7.png](7.png)