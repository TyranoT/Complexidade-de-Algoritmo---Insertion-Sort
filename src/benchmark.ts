import { InsertionSort, VERSOES } from "./InsertionSort.ts";

type Cenario = "aleatorio" | "decrescente" | "crescente";

function gerar(n: number, cenario: Cenario): Float64Array {
  if (cenario === "crescente") return Float64Array.from({ length: n }, (_, i) => i);
  if (cenario === "decrescente") return Float64Array.from({ length: n }, (_, i) => n - i);
  return Float64Array.from({ length: n }, () => Math.random());
}

/** Mediana de `repeticoes` execuções, para reduzir o ruído do JIT/GC. */
function medir(fn: () => void, repeticoes: number): number {
  const tempos: number[] = [];
  for (let r = 0; r < repeticoes; r++) {
    const t0 = performance.now();
    fn();
    tempos.push(performance.now() - t0);
  }
  tempos.sort((a, b) => a - b);
  return tempos[repeticoes >> 1];
}

const tamanhos = (process.argv[2] ?? "1000,4000,16000").split(",").map(Number);
const repeticoes = Number(process.argv[3] ?? 3);
const cenarios: Cenario[] = ["decrescente", "aleatorio", "crescente"];

for (const v of VERSOES) InsertionSort[v](gerar(2000, "aleatorio")); // aquecimento do JIT

for (const cenario of cenarios) {
  console.log(`\n=== Cenário: ${cenario} (mediana de ${repeticoes} execuções) ===`);
  const linhas: Record<string, string | number>[] = [];
  for (const n of tamanhos) {
    const base = gerar(n, cenario);
    const tempos = VERSOES.map((v) => medir(() => InsertionSort[v](base.slice()), repeticoes));
    VERSOES.forEach((v, k) => {
      linhas.push({
        n,
        versao: v,
        "tempo (ms)": +tempos[k].toFixed(2),
        "ganho vs v0": tempos[k] > 0 ? `${(tempos[0] / tempos[k]).toFixed(1)}x` : "-",
      });
    });
  }
  console.table(linhas);
}
