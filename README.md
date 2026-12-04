# Atividade Android - Home, Second e Third

**Nome:** Freddeiko de Jesus Souza
**Turma:** G101662

App em Java com três telas que compara duas formas de devolver dados à Home:

- **Second** (sem launcher): reabre a Home com `startActivity` + `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP`; a Home recebe o dado em `onNewIntent` (MainActivity com `launchMode="singleTop"`).
- **Third** (com launcher): a Home usa `registerForActivityResult`; a Third devolve com `setResult(RESULT_OK, ...)` + `finish()`. Voltar pelo botão do sistema gera `RESULT_CANCELED` e a Home exibe "Nenhuma cor escolhida".

## Como rodar
Abra a pasta raiz no Android Studio (Gradle JDK 17, o JDK embutido do Android Studio serve) e aguarde o Gradle Sync. Depois execute no emulador ou celular.
