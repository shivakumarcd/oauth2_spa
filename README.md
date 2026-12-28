## React + Keycloak + Spring/Python(fastapi) backend

* Simple Oauth+OIDC setup using React front end and keycloak as IdP. 

* On Login, PKCE exchange happens and user is authenticated if present in Keycloak.

* For JWT authentication, React sends the access token issued by Keycloak with each protected API request. The backend verifies the token's signature using Keycloak's public keys and checks its issuer and expiration.

## Project architecture

```text
                         User
                           |
                           v
                    React SPA (5173)
                     /            \
             Login and logout    API requests
                   /                \
                  v                  v
           Keycloak (8081)      Backend (8082)
                  ^          Spring Boot or FastAPI
                  |                  |
                  +------------------+
                   Fetch public keys
```

| Component | Technology | Local port | Responsibility |
|---|---|---|---|
| `my-react-app` | React + TypeScript | 5173 | Displays pages and calls the API |
| Keycloak | Identity provider | 8081 | Handles login and logout and issues tokens |
| `spring_oauth` | Java + Spring Boot | 8082 | Validates JWTs and serves the API |
| `py_oauth` | Python + FastAPI | 8082 with the command below | Provides the same API routes in Python |

React calls `http://localhost:8082`. Run one backend at a time on that port.

## What the application does

* Visitors can open the About page and test the public API without signing in.
* Users can sign in and sign out through Keycloak.
* After login, React displays the user's name and email and offers a button to call the protected API.
* React Router redirects signed-out visitors who open `/user` to the home screen.
* In development, React logs decoded token claims in the browser console when available.

### API endpoints

| Endpoint | Access required | Spring Boot response | FastAPI response |
|---|---|---|---|
| `GET /public/test` | Public | A public test message | A public test message |
| `GET /api/me` | Valid access token | User ID (`sub`), username and email | A confirmation message and all access token claims |

For `GET /api/me`, React sends the HTTP header `Authorization: Bearer <access_token>`. The backend validates the token even if the request comes from outside the React app.

## To start the setup
* Start Keycloak container
* npm run dev: to start react service

### Start one of spring or Py resource serever
* cd java-spring project
* ./gradlew bootRun: to start spring project 
#### OR
* cd py project
* (Outdated) .venv/bin/uvicorn main:app --reload --port 8082  (change source if different)
* uv run fastapi dev main.py --port 8082
