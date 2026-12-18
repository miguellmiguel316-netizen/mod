# Capivara da Praia

Mod **Forge para Minecraft Java 1.20.1**. Adiciona uma capivara calma, passiva e sem habilidades especiais que aparece naturalmente em praias. Anda pela areia, olha ao redor e nada quando entra na água. GeckoLib fornece as animações de repouso, caminhada e nado.

## Zalith Launcher 2

- Use uma instalação de **Minecraft Java 1.20.1 + Forge 47.2.x** (Java 17).
- Instale **GeckoLib para Forge 1.20.1** na pasta `mods` do mesmo perfil.
- Copie `capivara-da-praia-1.0.0.jar` para essa pasta `mods` e inicie o perfil Forge.

O mod é identificado pelo Forge através de `META-INF/mods.toml` (ID `capivara_praia`). GeckoLib é dependência obrigatória e também deve estar instalado. Zalith é o launcher; o mod é destinado à edição **Java**, não Bedrock/PE.

## Build

O GitHub Actions compila o mod em cada push, pull request ou execução manual e publica o JAR como artefato do workflow. Baixe `capivara-da-praia-forge-1.20.1` na seção **Artifacts** de uma execução concluída. Ao enviar uma tag começando com `v` (por exemplo, `v1.0.0`), o workflow também anexa o JAR compilado à GitHub Release correspondente. A aparição nas praias é configurada com um Forge biome modifier. O workflow usa JDK 17 e Gradle 8.1.1. Localmente, com esses requisitos instalados, execute `gradle build`; o JAR fica em `build/libs/`. Ao carregar, o mod escreve uma mensagem de inicialização no log do Forge.
