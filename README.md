# SwitchBot MCP Server

SwitchBot MCP Server is a server for controlling SwitchBot devices through the [Model Context Protocol (MCP)](https://modelcontextprotocol.io/).
It enables MCP clients like Claude to list SwitchBot devices, check their status, and send commands (e.g., power operations).

## Features

This MCP server provides the following tools:

- `listDevices`: Retrieves a list of physical devices (Bots, Plugs, Curtains, etc.).
- `listInfraredRemotes`: Retrieves a list of infrared remote control devices.
- `getDeviceStatus`: Retrieves the current status (power state, temperature, humidity, etc.) of a specified device.
- `sendCommand`: Sends a command (on/off, temperature setting, etc.) to a device.

## Prerequisites

- Java 17 or higher
- SwitchBot API credentials (Token and Secret)
    - You can obtain these by going to "Profile" > "Settings" > "App Version" in the SwitchBot app and tapping it 10 times to enable "Developer Options".

## Configuration

Set the following environment variables or specify them in `switchbot-mcp-server/src/main/resources/application.properties`.

| Property | Environment Variable | Description |
|---|---|---|
| `switchbot.api.token` | `SWITCHBOT_API_TOKEN` | SwitchBot API Token |
| `switchbot.api.secret` | `SWITCHBOT_API_SECRET` | SwitchBot API Secret Token |

## Usage

### Running in Development Mode

Run the following command in the project root directory:

```bash
./gradlew :switchbot-mcp-server:quarkusDev
```

By default, an SSE (Server-Sent Events) endpoint will start at `http://localhost:8080`.

### Build and Run

```bash
./gradlew :switchbot-mcp-server:build
java -jar switchbot-mcp-server/build/quarkus-app/quarkus-run.jar
```

### Running with Docker

```bash
./gradlew :switchbot-mcp-server:build
docker build -f switchbot-mcp-server/src/main/docker/Dockerfile.jvm -t switchbot-mcp-server .
docker run -i --rm -p 8080:8080 \
  -e SWITCHBOT_API_TOKEN=your_token \
  -e SWITCHBOT_API_SECRET=your_secret \
  switchbot-mcp-server
```

## Registration with MCP Clients

To use with MCP clients like Claude Desktop, add the following to your configuration file (e.g., `claude_desktop_config.json`).

```json
{
  "mcpServers": {
    "switchbot": {
      "command": "java",
      "args": [
        "-jar",
        "path/to/switchbot-mcp-server/build/quarkus-app/quarkus-run.jar"
      ],
      "env": {
        "SWITCHBOT_API_TOKEN": "YOUR_TOKEN",
        "SWITCHBOT_API_SECRET": "YOUR_SECRET"
      }
    }
  }
}
```

*Note: The current implementation uses SSE, but you may need to configure it to use standard input/output (stdio) depending on the Quarkus MCP Server extension settings.*

## Development

This project has a multi-module structure:

- `switchbot-client`: SwitchBot API client library
- `switchbot-mcp-server`: MCP server implementation based on Quarkus

## License

[Apache License 2.0](LICENSE)
