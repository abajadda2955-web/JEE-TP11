TP Spring Security - Authentification avec Base de Données
Description du TP

Ce TP a pour objectif de mettre en place une authentification sécurisée avec Spring Security en utilisant une base de données MySQL pour stocker les utilisateurs et leurs rôles.

Contrairement aux TP précédents où les utilisateurs étaient stockés en mémoire, cette version permet une persistance réelle des données et une gestion plus professionnelle de la sécurité.

----

Technologies utilisées :

    Spring Boot 3.3.x

    Spring Security

    Spring Data JPA

    MySQL

    Thymeleaf

    Lombok

    BCryptPasswordEncode

  ----
  
  Captures d'écran
1. Page de connexion


<img width="625" height="411" alt="login" src="https://github.com/user-attachments/assets/83a16589-052c-4408-a37b-a3178049c3d6" />



Formulaire d'authentification avec comptes de test :

---

2. Page d'accueil après connexion


<img width="628" height="307" alt="home" src="https://github.com/user-attachments/assets/6fe70bf0-6b86-4157-b881-c5a86ae67cba" />


Redirection après authentification réussie vers /home avec :

    Lien vers l'espace utilisateur

    Lien vers l'espace administrateur

    Bouton de déconnexion

---

3. Données en base MySQL

<img width="731" height="120" alt="hash" src="https://github.com/user-attachments/assets/e1aa1d41-eb7b-4bf8-bb4a-3fc8a4c4f7ce" />


Extrait de la table user :

    Les mots de passe sont encodés avec BCrypt (chaîne $2a$...)

    L'utilisateur admin a un compte actif (active = 1)

    L'utilisateur user a également un compte actif


    
