# TP-12 — Service SOAP avec Apache CXF

Ce projet réalise le lab **code-first → WSDL → client → WS-Security** avec Java 17 et Maven.

## Contenu

- `HelloService` : contrat JAX-WS avec `SayHello` et `FindPerson`.
- `Person` : modèle sérialisable avec JAXB.
- `Server` : endpoint non sécurisé `http://localhost:8080/services/hello`.
- `SecureServer` : endpoint protégé par UsernameToken.
- `ClientDemo` : client Java JAX-WS minimal.
- tests JUnit : logique métier, sérialisation JAXB et sécurité de l'endpoint.

## Construire et tester

```powershell
mvn clean verify
```

Le test d'intégration vérifie qu'un appel sans token est refusé et qu'un appel avec `student / secret123` réussit.

## Lancer le service standard

```powershell
mvn exec:java -Dexec.mainClass=com.acme.cxf.Server
```

WSDL : <http://localhost:8080/services/hello?wsdl>

Dans un second terminal, lancer le client :

```powershell
mvn exec:java -Dexec.mainClass=com.acme.cxf.client.ClientDemo
```

## Lancer le service sécurisé

```powershell
mvn exec:java -Dexec.mainClass=com.acme.cxf.SecureServer
```

WSDL : <http://localhost:8080/services/hello-secure?wsdl>

Dans SoapUI, configurer un **Outgoing WS-Security Configuration** de type UsernameToken :

- Username : `student`
- Password : `secret123`
- Password type : `PasswordText`

Un appel sans UsernameToken produit une SOAP Fault. `PasswordText` doit être combiné à HTTPS en production.

## Requêtes attendues

- `SayHello("Karim")` → `Bonjour, Karim`
- `FindPerson("P-777")` → `Person{id="P-777", name="Ada Lovelace", age=36}`
