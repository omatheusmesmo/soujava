# soujava-hugo

Blog do SouJava migrated from WordPress para Hugo.

## Instalação do Hugo

### macOS
```bash
brew install hugo
```

### Linux
```bash
sudo apt install hugo
# ou
sudo snap install hugo
```

### Windows
```bash
choco install hugo -y
```

Consulte a [documentação oficial](https://gohugo.io/getting-started/installing/) para outras opções.

## Desenvolvimento

```bash
hugo server
# Site disponível em http://localhost:1313
```

## Build para produção

```bash
hugo
# Output em public/
```

## Estrutura

```
content/     # Posts e páginas (Markdown)
layouts/     # Templates HTML
static/      # Arquivos estáticos e imagens migradas
archetypes/  # Templates para novos conteúdos
```

## Nota

- `public/` é gerado automaticamente - não commitar
- Imagens do WordPress estão em `static/wp-content/uploads/`
- Consulte `MIGRATION_GUIDE.md` para detalhes da migração
