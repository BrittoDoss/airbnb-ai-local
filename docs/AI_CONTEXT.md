# AI Context

## Domain
Airbnb-like booking platform

## Layers
Frontend -> API Gateway -> AI Orchestrator -> MCP -> Backend Services

## Backend Services
- listing-service
- booking-service
- payment-service

## Rules
- booking must be validated by backend
- payment must be completed before booking confirmation
- AI is not source of truth
- MCP mediates tool access
