# Complexidade de Algoritmo — Insertion Sort

Classe `InsertionSort` (TypeScript) com 4 versões. **Todas são Θ(n²)**; cada versão reduz a **constante** que multiplica o n².

| Versão | Técnica | f(n) no vetor decrescente | Constante |
|---|---|---|---|
| **v0** | Trocas (swap) | 6,5n² - 2,5n - 2 | **6,5** |
| **v1** | Deslocamento (guarda a chave) | 3,5n² + 5,5n - 7 | **3,5** |
| **v2** | Deslocamento + sentinela | 3n² + n + 2 | **3** |
| **v3** | Busca binária + cópia em bloco | n² + 8n - 7 + 7·L(n) | **1** |

A prova completa, com contagem linha a linha, c1, c2, n0 e Bhaskara, está em [docs/analise-big-theta.md](docs/analise-big-theta.md).

## Arquivos

- `src/InsertionSort.ts`: a classe com as 4 versões (métodos estáticos `v0`, `v1`, `v2`, `v3`).
- `src/contagem.ts`: conta as operações linha a linha e confere cada fórmula f(n) da prova.
- `src/testes.ts`: testa a corretude das 4 versões contra o `sort` nativo.
- `src/benchmark.ts`: mede o tempo real das 4 versões.

## Como executar (Node ≥ 23.6, roda `.ts` direto)

```bash
npm start
```

Roda tudo em sequência e para no primeiro erro:
1. testes de corretude das 4 versões;
2. conferência das fórmulas f(n) da prova;
3. benchmark de tempo (n = 1000, 4000, 16000).

Para rodar só uma etapa: `npm test`, `npm run contagem` ou `npm run bench`.

## Uso

```ts
import { InsertionSort } from "./src/InsertionSort.ts";

const v = Float64Array.from([5, 2, 9, 1]);
InsertionSort.v3(v); // ordena no próprio vetor: [1, 2, 5, 9]
```

Use `Float64Array` com a v3: em `Array` comum o V8 não otimiza o `copyWithin`.
