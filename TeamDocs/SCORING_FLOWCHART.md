# Driver Scoring Flowchart (P/G)

```mermaid
flowchart TD
    A[Match Start] --> B{Autonomous}
    B -->|Tag| C[Init Pose + Intake]
    B -->|No Tag| D[Fallback Pose]
    C --> E[Detect Pattern 2P+1G]
    D --> E
    E -->|Found| F[Deposit Correct Zone]
    E -->|Not Found| G[Park Alliance Zone]
    F --> H[End Auto]
    G --> H[End Auto]
    H --> I{TeleOp}
    I --> J[Intake -> Sorter]
    J --> K{Pattern?}
    K -->|Yes| L[Shoot Set 2P+1G]
    K -->|No| M[Shoot Singles]
    L --> N[Repeat]
    M --> N
    N --> O[Final 30s Endgame]
```
