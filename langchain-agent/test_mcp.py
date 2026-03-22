import requests
import json

url = "http://localhost:8083/mcp/execute"

payload = {
    "toolName": "semantic_search",
    "input": {
        "query": "cheap cozy place near center"
    }
}

try:
    response = requests.post(url, json=payload, timeout=60)
    response.raise_for_status()

    data = response.json()

    print("✅ MCP Response:")
    print(json.dumps(data, indent=2))

except Exception as e:
    print("❌ Error:", e)