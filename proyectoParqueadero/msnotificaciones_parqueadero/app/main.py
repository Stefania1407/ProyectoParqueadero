from fastapi import FastAPI

app = FastAPI(title="ms-parking-notifications")
@app.get("/health")
def health():
    return {"status":"ok"}
