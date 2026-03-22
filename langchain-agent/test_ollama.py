import requests

payload = {
    "model": "llama3.2",
    "prompt": "Say hello in one line",
    "stream": False
}

response = requests.post("http://localhost:11434/api/generate", json=payload, timeout=60)
response.raise_for_status()

data = response.json()
print(data["response"])