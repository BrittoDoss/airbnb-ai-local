from langchain_community.llms import Ollama
from langchain.agents import initialize_agent
from langchain.agents import AgentType
from tools import search_listings, create_booking

# 1. LLM
llm = Ollama(model="llama3.2")

# 2. Tools
tools = [search_listings, create_booking]

# 3. Agent
agent = initialize_agent(
    tools=tools,
    llm=llm,
    agent=AgentType.ZERO_SHOT_REACT_DESCRIPTION,
    verbose=True
)

def main():
    print("🚀 LangChain Agent Ready (type 'exit' to quit)\n")

    while True:
        user_input = input("User: ").strip()

        if user_input.lower() == "exit":
            break

        try:
            response = agent.run(user_input)
            print("\nAI:", response, "\n")

        except Exception as e:
            print("\n❌ Error:", e, "\n")


if __name__ == "__main__":
    main()