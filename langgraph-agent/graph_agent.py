import requests
from langgraph.graph import StateGraph, END
from langchain_community.llms import Ollama
from typing import TypedDict

# 🧠 STATE (like your ConversationContext)
class AgentState(TypedDict):
    input: str
    action: str
    last_result: str


llm = Ollama(model="llama3.2")


# 🧠 Node 1 — Decide action
def decide(state: AgentState):
    user_input = state["input"]

    prompt = f"""
    Decide action:
    - search_listings
    - semantic_search
    - create_booking

    Input: {user_input}

    Return ONLY action name.
    """

    action = llm.invoke(prompt).strip().lower()

    return {
        "input": user_input,
        "action": action,
        "last_result": state.get("last_result", "")
    }


# 🧱 Node 2 — Execute MCP
def execute(state: AgentState):
    action = state["action"]
    user_input = state["input"]

    if "semantic" in action:
        payload = {
            "toolName": "semantic_search",
            "input": {"query": user_input}
        }
    elif "book" in action:
        payload = {
            "toolName": "create_booking",
            "input": {}
        }
    else:
        payload = {
            "toolName": "search_listings",
            "input": {}
        }

    response = requests.post(
        "http://localhost:8083/mcp/execute",
        json=payload
    )

    return {
        "input": user_input,
        "action": action,
        "last_result": str(response.json())
    }


# 🧱 Build graph
builder = StateGraph(AgentState)

builder.add_node("decide", decide)
builder.add_node("execute", execute)

builder.set_entry_point("decide")

builder.add_edge("decide", "execute")
builder.add_edge("execute", END)

graph = builder.compile()


# ▶️ Run loop
def main():
    print("🚀 LangGraph Agent Ready")

    while True:
        user_input = input("User: ")

        if user_input == "exit":
            break

        result = graph.invoke({
            "input": user_input
        })

        print("AI:", result["last_result"])


if __name__ == "__main__":
    main()