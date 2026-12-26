# Movies Proxy

<p align="center">
  <img src="docs/brand/movies-proxy-logo.webp" alt="Símbolo oficial do Movies Proxy enviado pelo criador" width="260">
</p>

<p align="center">
  <strong>Seu player de mídia. Suas listas. Seu controle.</strong><br>
  Projeto Android de código aberto em adaptação para smartphones.
</p>

> **Importante:** o Movies Proxy não fornece canais, filmes, séries ou listas. O aplicativo é apenas um reprodutor: você adiciona suas próprias fontes, como listas M3U/M3U8, acesso Xtream Codes ou portal Stalker. Utilize somente conteúdos e serviços que você tenha autorização para acessar.

---

## Sobre o projeto

O **Movies Proxy** é uma versão personalizada e em desenvolvimento baseada no projeto de código aberto IPVIO Stream. A proposta é manter os recursos úteis do player original e adaptar a experiência visual e de navegação à identidade Movies Proxy, com interface escura, tons de vinho e vermelho e foco no uso em celulares.

Esta adaptação está em andamento. Algumas telas e comportamentos ainda podem refletir a estrutura original e serão ajustados gradualmente. O README descreve os recursos presentes na base do projeto; isso não significa que toda a reformulação visual já esteja concluída.

## Prévia da interface Movies Proxy

As imagens abaixo são uma **prévia conceitual** da versão mobile, com filmes conhecidos, cartazes, títulos em português e notas de exemplo. Elas não são capturas de tela de uma versão já compilada do aplicativo. As notas 7,0 são apenas ilustrativas e não representam avaliações oficiais.

<p align="center">
  <img src="docs/mockups/movies-proxy-mobile-preview.svg" alt="Catálogo conceitual do Movies Proxy com cartazes de filmes, títulos em português e notas ilustrativas de 7,0" width="100%">
</p>

As telas finais serão substituídas por capturas reais conforme a interface for implementada e testada em um aparelho Android.

## Recursos da base do aplicativo

- **TV ao vivo:** reprodução de canais, categorias, favoritos e guia de programação (EPG), quando a lista ou o provedor disponibilizar esses dados.
- **Retomar e gravar transmissões:** buffer local para pausar/voltar a transmissão e gravação do programa atual, conforme compatibilidade do dispositivo e da fonte.
- **Catch-up:** acesso a programas anteriores quando o provedor oferecer esse recurso.
- **Filmes e séries:** catálogo, detalhes, temporadas, episódios, histórico e continuidade de reprodução, conforme os dados disponíveis na lista.
- **Várias listas:** possibilidade de adicionar mais de uma fonte e combinar conteúdos.
- **Esportes:** área de partidas, competições e canais esportivos, dependendo dos dados fornecidos.
- **Player integrado:** seleção de áudio e legendas, avanço/retrocesso, reprodução automática do próximo episódio e suporte a formatos como HLS, MPEG-DASH e MPEG-TS.
- **Perfis e controle parental:** históricos e favoritos separados por perfil, além de proteção por PIN.
- **Busca e controle pelo celular:** recursos de busca, configuração de listas e controle remoto pela rede local, conforme a tela e o dispositivo utilizados.
- **Backup e sincronização:** opções de backup, transferência entre dispositivos e sincronização via Google Drive.
- **Personalização:** temas, cores, fundos, fontes e ajustes de visualização.

A disponibilidade de cada recurso depende da versão, do dispositivo, da compatibilidade do player e das informações oferecidas pela sua fonte de conteúdo.

## Como adicionar uma lista

O aplicativo aceita os formatos de conexão disponíveis na base do projeto:

1. Abra a área de listas ou playlists.
2. Escolha o tipo de fonte: **Xtream Codes**, **URL M3U/M3U8**, **arquivo M3U** ou **portal Stalker**.
3. Informe os dados solicitados e salve.
4. Aguarde o carregamento do conteúdo.

Não compartilhe seu usuário, senha, URL privada ou arquivo de playlist publicamente. Esses dados podem dar acesso à sua conta ou ao serviço contratado.

## Requisitos

- Dispositivo Android compatível.
- Conexão com a internet para carregar listas e reproduzir conteúdos online.
- Uma lista ou serviço de conteúdo fornecido pelo próprio usuário.

A base do projeto declara suporte a Android 7.0 (API 24) ou superior. A compatibilidade final desta adaptação será confirmada durante os testes em aparelhos reais.

## Imagens e identidade visual

O banner acima apresenta a identidade visual do **Movies Proxy**. As capturas de tela antigas da base IPVIO foram retiradas desta página para não apresentar imagens do aplicativo original como se já fossem telas finais do Movies Proxy. Novas capturas serão adicionadas conforme a interface personalizada for implementada e testada.

## Privacidade e segurança

- As chaves de APIs opcionais são armazenadas localmente no dispositivo, conforme o funcionamento da base do projeto.
- Ao adicionar uma lista Xtream ou outra fonte privada, os dados de acesso são utilizados para conectar ao serviço informado pelo usuário.
- O controle remoto pela rede local utiliza comunicação HTTP e código de acesso; use-o somente em uma rede Wi-Fi confiável.
- O aplicativo permite tráfego HTTP simples porque alguns provedores disponibilizam transmissões sem HTTPS. Isso não torna essas conexões criptografadas.
- Recursos opcionais de sincronização e serviços externos podem transmitir os dados necessários para funcionar. Consulte a documentação correspondente antes de ativá-los.

## Serviços e chaves opcionais

A base do projeto pode integrar serviços externos para complementar informações de filmes e séries:

| Serviço | Finalidade |
|---|---|
| TMDB | Capas, descrições, elenco, trailers e gêneros |
| OMDb | Avaliações do IMDb e Rotten Tomatoes |
| MDBList | Avaliações adicionais e listas públicas |
| SubDL / OpenSubtitles | Busca de legendas |
| TheIntroDB | Informações de abertura, recapitulação e créditos |

Essas integrações são opcionais e podem exigir chaves próprias. Sem elas, o funcionamento depende das informações fornecidas pela sua lista ou provedor. O uso das marcas e APIs de terceiros não significa que esses serviços endossem ou certifiquem o Movies Proxy.

## Documentação

A documentação técnica herdada da base está disponível em:

| Documento | Conteúdo |
|---|---|
| [Perguntas frequentes](docs/FAQ.md) | Dúvidas e problemas comuns |
| [Uso pelo celular](docs/PHONE.md) | Busca, configuração de listas e controle remoto |
| [Legendas](docs/SUBTITLES.md) | Configuração dos serviços de legendas |
| [Configurações](docs/SETTINGS.md) | Opções disponíveis no aplicativo |
| [Google Drive](docs/GOOGLE_DRIVE.md) | Sincronização e backup |
| [Recursos](docs/FEATURES.md) | Relação de funcionalidades |
| [Arquitetura](docs/ARCHITECTURE.md) | Estrutura técnica do projeto |
| [Segurança](docs/SECURITY.md) | Observações de segurança |
| [Privacidade](docs/PRIVACY.md) | Informações sobre privacidade |
| [Histórico de alterações](CHANGELOG.md) | Alterações da base do projeto |

Alguns documentos ainda estão em inglês e serão traduzidos e revisados ao longo da adaptação.

## Compilação para desenvolvimento

É necessário ter o Android Studio, o Android SDK e o Java 21 configurados.

```bash
git clone https://github.com/attackmassive34-lgtm/movies-proxy-android.
cd movies-proxy-android.
./gradlew assembleDebug
```

O APK de depuração é gerado em:

```
app/build/outputs/apk/debug/
```

O repositório também possui um fluxo do GitHub Actions para executar testes e gerar APKs. Consulte a aba **Actions** para acompanhar as compilações disponíveis. Um APK só deve ser considerado pronto para instalação depois que a compilação terminar com sucesso e o arquivo gerado for verificado.

## Créditos e licença

O Movies Proxy é uma adaptação baseada no **IPVIO Stream**, projeto original de [Emrodev](https://github.com/Emrodev/IPVIO-Stream). O projeto-base é distribuído sob a licença **GNU GPL v3.0**. Esta adaptação mantém a licença e os avisos de terceiros aplicáveis; consulte o arquivo [LICENSE](LICENSE) e [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

O Movies Proxy é um projeto independente e não é afiliado, patrocinado ou endossado pelo projeto IPVIO Stream, por provedores de IPTV ou pelos serviços externos mencionados.

---

<p align="center">
  <strong>MOVIES PROXY</strong><br>
  <sub>Uma identidade própria para um player em evolução.</sub>
</p>
