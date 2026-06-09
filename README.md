# Escadas — Recursividade e Memoização

Programa em Java que calcula de quantas maneiras distintas é possível subir uma escada de `n` degraus, podendo avançar **1** ou **2** degraus por vez.

## Problema

Dado um número `n` de degraus, quantas combinações distintas de passos existem para chegar ao topo?

Exemplo:
| n | Resultado |
|---|-----------|
| 2 | 2 |
| 3 | 3 |
| 4 | 5 |

A resposta segue a relação **F(n) = F(n - 1) + F(n - 2)**, equivalente à sequência de Fibonacci.

## Como o código funciona

1. **`main`** — Lê o valor de `n`, cria um array `memo` para cache e chama `contarManeiras`.

2. **`contarManeiras(n, memo)`** — Resolve o problema recursivamente:
   - **Casos base:** `n == 1` retorna `1`; `n == 2` retorna `2`.
   - **Memoização:** se `memo[n]` já foi calculado, retorna o valor salvo.
   - **Recursão:** soma as maneiras de chegar a `(n - 1)` com as de chegar a `(n - 2)`.

3. **Por que F(n) = F(n - 1) + F(n - 2)?**  
   Para estar no degrau `n`, o último passo foi de 1 ou 2 degraus. Se foi de 1, faltava subir `n - 1`; se foi de 2, faltava subir `n - 2`. Somando essas possibilidades, obtemos o total.

A memoização evita recalcular os mesmos subproblemas, reduzindo a complexidade de exponencial para **O(n)**.
