## React + Keycloak + Spring/Python(fastapi) backend

* Simple Oauth+OIDC setup using React front end and keycloak as IdP. 

* On Login, PKCE exchange happens and user is authenticated if present in Keycloak.

## To start the setup
* Start Keycloak container
* npm run dev: to start react service

### Start one of spring or Py resource serever
* cd java-spring project
* ./gradlew bootRun: to start spring project 
### OR
* cd py project
* (Outdated) .venv/bin/uvicorn main:app --reload --port 8082  (change source if different)
* uv run fastapi dev main.py --port 8082
