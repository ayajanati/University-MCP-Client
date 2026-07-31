# demo-universite-client — MCP + Gemini Chat Client

A Spring Boot application that connects to an MCP server and exposes a `/chat` HTTP endpoint powered by **Google Gemini** via Spring AI. Gemini calls tools exposed by the MCP server to answer questions.

Companion server project: **[University-MCP-Server](https://github.com/ayajanati/university-mcp-server.git)**.

## Tech stack

- Java 17
- Spring Boot 3.4.5
- Spring AI MCP Client Starter (stdio transport)
- Spring AI Google GenAI Starter (Gemini 2.5 Flash)
- Maven

## Configuration

Set your Gemini API key as an environment variable — never commit it:

\`\`\`bash
export GOOGLE_GENAI_API_KEY=your-real-key-here
\`\`\`

Update `src/main/resources/mcp-servers.json` to point at the built server jar's absolute path on your machine.

## Build & Run

\`\`\`bash
./mvnw clean package
export GOOGLE_GENAI_API_KEY=your-real-key-here
./mvnw spring-boot:run
\`\`\`

App runs on port `8089`.

## Try it

\`\`\`bash
curl "http://localhost:8089/chat?message=What%20modules%20do%20I%20have%20this%20semester%3F"
\`\`\`

## Notes

- **Never commit real API keys** — this repo reads the key from an environment variable.
