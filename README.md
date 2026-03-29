# TP11 - Authentification JPA avec Spring Security

## Description

Application web Spring Boot qui remplace l'authentification en mémoire par une authentification
basée sur une base de données MySQL. Les utilisateurs et leurs rôles sont persistés en base,
et les mots de passe sont sécurisés avec l'algorithme BCrypt.

---

## Technologies utilisées

- Java 17
- Spring Boot 3.2
- Spring Security
- Spring Data JPA
- MySQL
- Thymeleaf
- Maven

---

## Structure du projet

<img width="660" height="797" alt="image" src="https://github.com/user-attachments/assets/2fec221c-3002-4349-b3d3-94012b9702e4" />


---

## Prérequis

- Java 17+
- MySQL (XAMPP ou autre)
- Maven

---

## Configuration de la base de données

Créer la base de données dans phpMyAdmin ou MySQL :

```sql
CREATE DATABASE auth_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```


---

## Lancer le projet

```bash
mvn spring-boot:run
```

Puis ouvrir dans le navigateur :

```
http://localhost:8080
```

---

## Comptes disponibles

Les comptes sont créés automatiquement au premier démarrage :

| Utilisateur | Mot de passe | Role |
|-------------|--------------|------|
| `admin_sys` | `Admin@2024` | ADMIN + USER |
| `etudiant` | `Etudiant@123` | USER |

---

## Regles d'acces

| URL | Acces autorise |
|-----|----------------|
| `/login` | Tout le monde |
| `/dashboard` | Utilisateurs connectes |
| `/user/espace` | USER et ADMIN |
| `/admin/panel` | ADMIN uniquement |

---

## Comportements attendus

| Action | Resultat |
|--------|----------|
| Acces sans connexion | Redirection vers `/login` |
| Mauvais identifiants | Message d'erreur sur `/login` |
| Connexion reussie | Redirection vers `/dashboard` |
| Deconnexion | Redirection vers `/login` avec confirmation |
| Acces `/admin` sans role ADMIN | Erreur 403 |

---

## Points cles de Spring Security

- `DaoAuthenticationProvider` : pont entre Spring Security et la base de donnees
- `UserDetailsService` : interface implementee pour charger les utilisateurs
- `BCryptPasswordEncoder` : algorithme de hachage pour securiser les mots de passe
- `@ManyToMany` : un utilisateur peut avoir plusieurs roles
- `FetchType.EAGER` : les roles sont charges automatiquement avec l'utilisateur


---

## Demo 

https://github.com/user-attachments/assets/95d7f26a-1802-475f-bc13-229d127e34bc



