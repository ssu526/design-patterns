# Proxy Pattern
Core idea: Proxy = a wrapper that controls access to the real object. Client → Proxy → Real Object

### Problem it solves
Direct access to an object can be:
- expensive (e.g., loading large data)
- unsafe (needs security checks)
- unnecessary (lazy loading)
- unmonitored (no logging)

<br/>

Analogy: You don’t directly access the bank system (real object). You go through a payment gateway (proxy). The gateway can check security, validate transaction, log requests, block fraud. Then it forwards the request to the real bank system.