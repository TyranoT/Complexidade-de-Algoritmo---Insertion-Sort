/**
 * Verificação das fórmulas f(n) de docs/analise-big-theta.md.
 *
 * Cada função abaixo é uma CÓPIA instrumentada da versão correspondente de
 * InsertionSort.ts: soma as operações elementares linha a linha, com a mesma
 * convenção do documento (atribuição = 1, acesso v[x] = 1, operador = 1,
 * comparação = 1). Roda no vetor decrescente e compara com a fórmula.
 */

type Contador = (v: Float64Array) => number;

const ops0: Contador = (v) => {
  const n = v.length;
  let op = 1; // i = 1
  for (let i = 1; ; i++) {
    op++; // i < n
    if (!(i < n)) break;
    op++; // j = i
    let j = i;
    while (true) {
      op++; // j > 0
      if (!(j > 0)) break;
      op += 4; // j - 1, v[j - 1], v[j], >
      if (!(v[j - 1] > v[j])) break;
      op += 3; // tmp =, j - 1, v[j - 1]
      const tmp = v[j - 1];
      op += 3; // j - 1, v[j - 1] =, v[j]
      v[j - 1] = v[j];
      op += 1; // v[j] =
      v[j] = tmp;
      op += 1; // j--
      j--;
    }
    op++; // i++
  }
  return op;
};

const ops1: Contador = (v) => {
  const n = v.length;
  let op = 1; // i = 1
  for (let i = 1; ; i++) {
    op++; // i < n
    if (!(i < n)) break;
    op += 2; // chave =, v[i]
    const chave = v[i];
    op += 2; // j =, i - 1
    let j = i - 1;
    while (true) {
      op++; // j >= 0
      if (!(j >= 0)) break;
      op += 2; // v[j], > chave
      if (!(v[j] > chave)) break;
      op += 3; // j + 1, v[j + 1] =, v[j]
      v[j + 1] = v[j];
      op += 1; // j--
      j--;
    }
    op += 2; // j + 1, v[j + 1] =
    v[j + 1] = chave;
    op++; // i++
  }
  return op;
};

const ops2: Contador = (v) => {
  const n = v.length;
  let op = 1; // iMin = 0
  let iMin = 0;
  op++; // k = 1
  for (let k = 1; ; k++) {
    op++; // k < n
    if (!(k < n)) break;
    op += 3; // v[k], v[iMin], <
    if (v[k] < v[iMin]) {
      op++; // iMin = k
      iMin = k;
    }
    op++; // k++
  }
  op += 2; // tmp =, v[0]
  const tmp = v[0];
  op += 2; // v[0] =, v[iMin]
  v[0] = v[iMin];
  op += 1; // v[iMin] =
  v[iMin] = tmp;
  op++; // i = 2
  for (let i = 2; ; i++) {
    op++; // i < n
    if (!(i < n)) break;
    op += 2; // chave =, v[i]
    const chave = v[i];
    op += 2; // j =, i - 1
    let j = i - 1;
    while (true) {
      op += 2; // v[j], > chave
      if (!(v[j] > chave)) break;
      op += 3; // j + 1, v[j + 1] =, v[j]
      v[j + 1] = v[j];
      op += 1; // j--
      j--;
    }
    op += 2; // j + 1, v[j + 1] =
    v[j + 1] = chave;
    op++; // i++
  }
  return op;
};

const ops3: Contador = (v) => {
  const n = v.length;
  let op = 1; // i = 1
  for (let i = 1; ; i++) {
    op++; // i < n
    if (!(i < n)) break;
    op += 2; // chave =, v[i]
    const chave = v[i];
    op += 2; // lo = 0, hi = i
    let lo = 0;
    let hi = i;
    while (true) {
      op++; // lo < hi
      if (!(lo < hi)) break;
      op += 3; // meio =, lo + hi, >> 1
      const meio = (lo + hi) >> 1;
      op += 2; // v[meio], > chave
      if (v[meio] > chave) {
        op++; // hi = meio
        hi = meio;
      } else {
        op += 2; // lo =, meio + 1
        lo = meio + 1;
      }
    }
    op += 1 + 2 * (i - lo); // lo + 1  +  (1 leitura + 1 escrita) por elemento copiado
    v.copyWithin(lo + 1, lo, i);
    op += 1; // v[lo] =
    v[lo] = chave;
    op++; // i++
  }
  return op;
};

/** L(n) = Σ_{i=1}^{n-1} (⌊log2 i⌋ + 1): iterações da busca binária no vetor decrescente. */
function L(n: number): number {
  let s = 0;
  for (let i = 1; i < n; i++) s += Math.floor(Math.log2(i)) + 1;
  return s;
}

const formulas: Record<string, { conta: Contador; f: (n: number) => number; texto: string }> = {
  v0: { conta: ops0, f: (n) => 6.5 * n * n - 2.5 * n - 2, texto: "6,5n² - 2,5n - 2" },
  v1: { conta: ops1, f: (n) => 3.5 * n * n + 5.5 * n - 7, texto: "3,5n² + 5,5n - 7" },
  v2: { conta: ops2, f: (n) => 3 * n * n + n + 2, texto: "3n² + n + 2 (n >= 3)" },
  v3: { conta: ops3, f: (n) => n * n + 8 * n - 7 + 7 * L(n), texto: "n² + 8n - 7 + 7·L(n)" },
};

const decrescente = (n: number) => Float64Array.from({ length: n }, (_, i) => n - i);
const tamanhos = [3, 4, 5, 10, 16, 64, 77, 100, 1000, 5000];

let erros = 0;
for (const [versao, { conta, f, texto }] of Object.entries(formulas)) {
  console.log(`\n${versao}: f(n) = ${texto}`);
  const linhas = tamanhos.map((n) => {
    const medido = conta(decrescente(n));
    const formula = f(n);
    if (medido !== formula) erros++;
    return { n, medido, formula, confere: medido === formula ? "Sim" : "NÃO", "f(n)/n²": +(medido / (n * n)).toFixed(3) };
  });
  console.table(linhas);
}
console.log(erros ? `\n${erros} divergência(s)!` : "\nTodas as fórmulas conferem com a contagem real.");
process.exit(erros ? 1 : 0);
