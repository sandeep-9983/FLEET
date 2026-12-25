from fastapi import FastAPI
from pydantic import BaseModel
from typing import List, Optional

app = FastAPI(title="FleetIQ Optimisation Service", version="0.1.0")

@app.get("/health")
async def health_check():
    return {"status": "healthy", "service": "optimisation-service"}

@app.get("/")
async def root():
    return {"message": "FleetIQ Optimisation Service API"}

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
