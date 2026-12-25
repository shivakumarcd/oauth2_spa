from fastapi import APIRouter

routerPub = APIRouter()

@routerPub.get("/public/test")
def get_public():
    return {"message": "Hello from the py_oauth public endpoint!22222222-"}