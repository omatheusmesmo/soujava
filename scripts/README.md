# Scripts de Migração

Scripts usados para converter o site WordPress (exportação estática) para Hugo.

## convert.py

Converte arquivos HTML exportados do WordPress para Markdown compatível com Hugo.

### Uso

```bash
python convert.py <diretorio_html> <diretorio_output>
```

### Exemplo

```bash
python convert.py ./html-export ./content
```

### O que faz

- Extrai título, data, autor, categorias e tags
- Converte conteúdo HTML para Markdown
- Preserva comentários antigos do WordPress
- Corrige URLs de imagens para funcionar com o Hugo
- Detecta imagem de destaque

### Requisitos

- Python 3
- HTML exportado do WordPress (via Simply Static ou similar)
