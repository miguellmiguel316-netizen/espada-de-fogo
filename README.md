# Espada de Fogo

Mod para **Minecraft Java 1.20.1 com Forge 47.2.0**.

Adiciona a **Espada de Fogo**, uma espada baseada em netherite que:

- causa o dano normal de uma espada de netherite;
- aplica o efeito personalizado **Queimadura** por 5 segundos ao acertar;
- causa 2 pontos de dano mágico a cada 40 ticks, com partículas discretas;
- é resistente ao fogo e aparece em um Creative Tab próprio.

## Como obter a espada

- No modo criativo, abra o Creative Tab **Espada de Fogo**; ou
- use o comando:

  ```text
  /give @s espada_de_fogo:espada_de_fogo
  ```

- No modo sobrevivência, combine uma **espada de netherite**, **pó de blaze** e uma **carga de fogo** em uma bancada de crafting.

## Compilar

Requisitos: **JDK 17** e acesso à internet para baixar o Gradle e as dependências do Forge.

No Linux/macOS:

```bash
./gradlew build
```

No Windows:

```bat
gradlew.bat build
```

O JAR será gerado em `build/libs/`.

Para abrir o cliente de desenvolvimento:

```bash
./gradlew runClient
```

Para iniciar um servidor de desenvolvimento:

```bash
./gradlew runServer
```

## GitHub Actions

O workflow `.github/workflows/build.yml` compila o mod com Java 17 a cada push no branch atual e também pode ser executado manualmente pela aba **Actions**. O JAR gerado fica disponível como artefato da execução.

## Estrutura

- `src/main/java/com/espadadefogo/` — código do mod;
- `src/main/resources/assets/espadadefogo/` — textura, modelo e traduções;
- `src/main/resources/data/espadadefogo/recipes/` — receita de crafting;
- `src/main/resources/META-INF/mods.toml` — metadados e dependências.

## Identificadores

- Mod ID: `espadadefogo`
- Item ID: `espadadefogo:espada_de_fogo`
- Minecraft: `1.20.1`
- Forge: `47.2.0`
