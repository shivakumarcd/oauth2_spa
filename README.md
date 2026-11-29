## React + Keycloak + Spring backend

* Simple Oauth+OIDC setup using React front end and keycloak as IdP. 

* On Login, PKCE exchange happens and user is authenticated if present in Keycloak.

## To start the setup
* Start Keycloak container
* npm run dev: to start react service
* ./gradlew bootRun: to start spring project