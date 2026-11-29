import { InsertionSort, VERSOES } from "./InsertionSort.ts";

function aleatorio(n: number, max = 1000): number[] {
  return Array.from({ length: n }, () => Math.floor(Math.random() * max) - max / 2);
}

const casosFixos: number[][] = [
  [],
  [1],
  [2, 1],
  [1, 2, 3, 4, 5],
  [5, 4, 3, 2, 1],
  [3, 3, 3, 3],
  [0, -1, 5, -10, 7, 7, 2],
];

const casos = [...casosFixos, ...Array.from({ length: 300 }, (_, k) => aleatorio(k % 60, k % 2 ? 10 : 1000))];

let falhas = 0;
let total = 0;

for (const caso of casos) {
  const esperado = [...caso].sort((x, y) => x - y).join();
  for (const v of VERSOES) {
    for (const entrada of [[...caso], Float64Array.from(caso)]) {
      total++;
      const obtido = Array.from(InsertionSort[v](entrada)).join();
      if (obtido !== esperado) {
        falhas++;
        console.error(`FALHA ${v} (${entrada.constructor.name}): entrada=[${caso}] obtido=[${obtido}]`);
      }
    }
  }
}

console.log(`${total - falhas}/${total} testes passaram.`);
process.exit(falhas ? 1 : 0);
