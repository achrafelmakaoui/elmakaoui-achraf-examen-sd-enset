# Solution de securite

## Authentification
- Keycloak comme serveur d'identite (OAuth2 / OpenID Connect).
- Le frontend React utilise le flux Authorization Code + PKCE et recoit un access token JWT.
- Le token est envoye dans le header `Authorization: Bearer <token>` a chaque requete vers la gateway.

## Controle des acces
- La gateway est un Resource Server OAuth2 (`spring-boot-starter-oauth2-resource-server`) : elle verifie la signature et l'expiration du JWT et rejette les requetes non authentifiees.
- Chaque micro-service est aussi Resource Server et verifie le token (defense en profondeur).
- Roles Keycloak : `CLIENT` (gerer ses beneficiaires et virements) et `ADMIN` (executer ou rejeter un virement).
- Regles avec `@PreAuthorize("hasRole('ADMIN')")` sur les commandes sensibles.
- Un client ne peut lire que ses propres beneficiaires et virements (filtre sur l'identifiant de l'utilisateur dans le token).
- Le chatbot transmet le token de l'utilisateur aux serveurs MCP pour n'exposer que ses donnees.

## Protection des communications
- HTTPS (TLS) entre le client et la gateway.
- mTLS entre les micro-services et vers Axon Server (certificats par service).
- Axon Server avec controle d'acces active (`axoniq.axonserver.accesscontrol.enabled=true`) et token par application.
- Seule la gateway est exposee a l'exterieur, les autres services sont dans un reseau prive Docker / Kubernetes.
- Secrets (cle OpenAI, mots de passe, tokens) dans des variables d'environnement, Docker secrets ou Kubernetes Secrets, jamais dans le code.
- Rate limiting sur la gateway (`RequestRateLimiter`) contre les abus.
