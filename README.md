# Bíblia Falada

Aplicativo Android de Bíblia falada em português, feito para ouvir a Palavra de Deus com facilidade.

## O que o app faz

- **Início** com saudação, versículo do dia e devocional diário com opção de ouvir.
- **Bíblia completa offline** (66 livros, Almeida Revisada Imprensa Bíblica, de fonte aberta), com Antigo e Novo Testamento.
- **Leitura em voz alta** versículo por versículo, com destaque do versículo atual, controle de velocidade da voz e tamanho da fonte.
- **Estudos** com trilhas e aulas que também podem ser ouvidas.
- **Pergunte**: busca por palavra-chave em todos os versículos, offline.
- **Conta local** com usuário e senha: criar conta, entrar e sair, com os dados de cada pessoa salvos separados no próprio aparelho.

## Conta e login local

Na aba **Conta** você pode criar uma conta com nome, usuário e senha, entrar e sair quando quiser.

- A conta é **local**: fica salva somente no aparelho, sem servidor e sem internet. Os dados não sincronizam entre celulares.
- Cada conta guarda os seus próprios dados: onde parou de ler, devocional concluído e progresso dos estudos. Uma conta não vê os dados da outra.
- A senha **nunca é guardada em texto puro**: o app salva apenas um hash SHA-256 com salt aleatório.
- Como não há e-mail cadastrado, **não há recuperação de senha**. Guarde bem a sua senha.
- Sem entrar, o app continua lendo e ouvindo normalmente; os dados de visitante passam para a primeira conta criada no aparelho.

## Estrutura do código

- `AndroidManifest.xml` — manifesto do app Android.
- `src/br/com/bibliafalada/MainActivity.java` — atividade principal (WebView + voz nativa do Android).
- `assets/index.html` — interface do app.
- `assets/biblia.json` — texto bíblico completo embutido.
- `res/values/styles.xml` — estilos.

## Requisitos

- Android 7.0 ou superior.
- A voz usa o sintetizador de voz (TTS) do aparelho, escolhendo automaticamente a melhor voz em português brasileiro instalada.

---

Feito com carinho para leitura e meditação diária. 🙏
