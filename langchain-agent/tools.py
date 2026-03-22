from langchain.tools import tool
import requests

@tool
def create_booking(input: str = "") -> str:
    """
    Book a listing. Input can be empty.
    """

    payload = {
        "toolName": "create_booking",
        "input": {}
    }

    response = requests.post(
        "http://localhost:8083/mcp/execute",
        json=payload,
        timeout=60
    )

    response.raise_for_status()
    return str(response.json())

@tool
def search_listings(query: str = "") -> str:
    """Search listings based on user query"""

    payload = {
        "toolName": "semantic_search" if query else "search_listings",
        "input": {"query": query} if query else {}
    }

    res = requests.post("http://localhost:8083/mcp/execute", json=payload)
    return res.json()
