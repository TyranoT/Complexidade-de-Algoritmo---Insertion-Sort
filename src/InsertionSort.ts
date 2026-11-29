/**
 * Insertion Sort em 4 versões, todas Θ(n²) no pior caso.
 * Cada versão reduz a CONSTANTE que multiplica o n².
 * A prova (contagem linha a linha) está em docs/analise-big-theta.md.
 *
 *   v0 — trocas (swap)                        f(n) = 6,5n² - 2,5n - 2
 *   v1 — deslocamento                         f(n) = 3,5n² + 5,5n - 7
 *   v2 — deslocamento + sentinela             f(n) = 3n² + n + 2
 *   v3 — busca binária + cópia em bloco       f(n) = n² + 8n - 7 + 7·L(n)
 */
export type Vetor = number[] | Float64Array;

export class InsertionSort {
  /** v0 — Troca vizinhos: 3 linhas por passo (tmp, v[j-1], v[j]). */
  static v0(v: Vetor): Vetor {
    const n = v.length;
    for (let i = 1; i < n; i++) {
      let j = i;
      while (j > 0 && v[j - 1] > v[j]) {
        const tmp = v[j - 1];
        v[j - 1] = v[j];
        v[j] = tmp;
        j--;
      }
    }
    return v;
  }

  /** v1 — Guarda a chave e só desloca: 1 escrita por passo. */
  static v1(v: Vetor): Vetor {
    const n = v.length;
    for (let i = 1; i < n; i++) {
      const chave = v[i];
      let j = i - 1;

      while (j >= 0 && v[j] > chave) {
        v[j + 1] = v[j];
        j--;
      }

      v[j + 1] = chave;
    }

    return v;
  }

  /**
   * v2 — Sentinela: o menor elemento vai para v[0] numa passada O(n).
   * Nenhuma chave passa de v[0], então o teste `j >= 0` sai do laço interno.
   */
  static v2(v: Vetor): Vetor {
    const n = v.length;
    if (n < 2) {
      return v;
    }

    let iMin = 0;

    for (let k = 1; k < n; k++) {
      if (v[k] < v[iMin]){
        iMin = k;
      }
    }

    const tmp = v[0];
    v[0] = v[iMin];
    v[iMin] = tmp;

    for (let i = 2; i < n; i++) {
      const chave = v[i];
      let j = i - 1;

      while (v[j] > chave) {
        v[j + 1] = v[j];
        j--;
      }

      v[j + 1] = chave;
    }

    return v;
  }

  /**
   * v3 — Busca binária acha a posição (O(log i) comparações) e o bloco
   * v[lo..i-1] é deslocado de uma vez com copyWithin (memmove nativo).
   * Use Float64Array para o copyWithin ser rápido; em Array comum o V8
   * não otimiza essa cópia. Busca "upper bound" → ordenação estável.
   */
  static v3(v: Vetor): Vetor {
    const n = v.length;

    for (let i = 1; i < n; i++) {
      const chave = v[i];
      let lo = 0;
      let hi = i;

      while (lo < hi) {
        const meio = (lo + hi) >> 1;
        if (v[meio] > chave){
          hi = meio;
        } else {
          lo = meio + 1;
        }
      }

      v.copyWithin(lo + 1, lo, i);
      v[lo] = chave;
    }
    return v;
  }
}

export type Versao = "v0" | "v1" | "v2" | "v3";
export const VERSOES: Versao[] = ["v0", "v1", "v2", "v3"];
