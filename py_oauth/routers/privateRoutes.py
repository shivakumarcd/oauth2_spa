
from fastapi import APIRouter
from fastapi import Depends
from secrity import verify_token

router = APIRouter()

@router.get("/api/me")
def me(user: dict = Depends(verify_token)):
    return {"message": "Token is valid", "claims": user}

