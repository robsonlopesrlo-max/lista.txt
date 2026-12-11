# Bíblia Falada

Aplicativo Android de Bíblia falada em português, feito para ouvir a Palavra de Deus com facilidade.

## O que o app faz

- **Início** com saudação, versículo do dia e devocional diário com opção de ouvir.
- **Bíblia completa offline** (66 livros, Almeida Revisada Imprensa Bíblica, de fonte aberta), com Antigo e Novo Testamento.
- **Leitura em voz alta** versículo por versículo, com destaque do versículo atual.
- **Estudos** com trilhas e aulas que também podem ser ouvidas.
- **Pergunte**: busca por palavra-chave em todos os versículos, offline.
- **Ajustes**: nome editável, cores do app (Marrom, Azul, Verde e Vinho), escolha de voz feminina ou masculina com botão de ouvir exemplo, velocidade da leitura e tamanho da letra — tudo salvo no aparelho.
- **Conta local** (dentro dos Ajustes) com usuário e senha: criar conta, entrar e sair, com os dados de cada pessoa salvos separados no próprio aparelho.

## Sobre a voz

A voz deste app é a **voz instalada no celular** (o sintetizador de voz/TTS do Android). O app escolhe automaticamente a melhor voz em português brasileiro do aparelho, feminina ou masculina conforme a sua escolha nos Ajustes, preferindo as vozes de maior qualidade e as vozes de rede, que costumam soar mais naturais. Se o aparelho só tiver voz de um gênero, o app ajusta o tom para aproximar do gênero escolhido.

> A voz bem natural da versão do app no Muse é gerada em servidor; no APK, sem servidor, a naturalidade depende das vozes instaladas no celular.

Para uma voz mais natural, instale/atualize os **Serviços de fala do Google (Google TTS)** na Play Store e baixe a voz em português brasileiro nas configurações de texto para fala do aparelho. Nos Ajustes do app há um botão que abre essas configurações e mostra qual voz será usada.

## Conta e login local

Na aba **Ajustes**, seção **Conta**, você pode criar uma conta com nome, usuário e senha, entrar e sair quando quiser.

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
- A voz usa o sintetizador de voz (TTS) do aparelho, escolhendo automaticamente a melhor voz em português brasileiro instalada, feminina ou masculina. Para voz mais natural, instale as vozes em português do Google TTS (veja "Sobre a voz" acima).

---

Feito com carinho para leitura e meditação diária. 🙏
