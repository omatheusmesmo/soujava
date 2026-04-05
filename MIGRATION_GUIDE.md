# Guia de Migração: WordPress (Static) para Hugo 🚀

Este documento detalha o processo de conversão do site **SouJava** de uma exportação estática do WordPress (via plugin Simply Static) para o gerador de sites estáticos **Hugo**.

## 📋 Visão Geral
O objetivo foi transformar milhares de arquivos HTML brutos em um site Hugo moderno, mantendo a estrutura de URLs original, recuperando metadados (autores, categorias, tags) e preservando comentários históricos.

---

## 🛠️ Passo a Passo Realizado

### 1. Preparação do Ambiente Hugo
*   Criação de um novo site Hugo: `hugo new site soujava-hugo`.
*   Configuração do `hugo.toml` para suportar:
    *   **Taxonomias**: Autores, Categorias e Tags.
    *   **Permalinks**: Padrão `/:year/:month/:day/:slug/` para manter o SEO do WordPress.
    *   **HTML Seguro**: Habilitação de `unsafe = true` no Goldmark para renderizar iframes (Eventos) e scripts originais.
    *   **Paginação**: Configurada para 10 itens por página.

### 2. Migração de Ativos Estáticos
*   As pastas `wp-content` e `wp-includes` foram movidas integralmente para a pasta `static/` do Hugo.
*   Isso garante que todas as imagens, CSS do tema original e arquivos JavaScript continuem funcionando via caminhos absolutos (ex: `/wp-content/uploads/...`).

### 3. Engenharia de Layout (Replicação do Tema)
Criamos layouts personalizados em `layouts/` para espelhar o design original:
*   `baseof.html`: Extraímos o Header e Footer exatos do HTML original.
*   `index.html`: Configurado para listar apenas conteúdos da seção `posts`.
*   `list.html`: Layout versátil que exibe o conteúdo da seção (ex: o iframe da página de Eventos) seguido pela listagem de posts filhos.
*   `single.html`: Layout para artigos, focando em legibilidade e exibição de metadados.

### 4. O Motor de Conversão (`convert.py`)
Desenvolvemos um script Python sob medida para processar a exportação estática. As principais funções são:
*   **Recursividade**: Varre todas as pastas ignorando arquivos de sistema do WordPress.
*   **Detecção de Tipo**: Identifica se o arquivo é um **Post** (pela estrutura de data) ou uma **Página** (pela hierarquia de pastas).
*   **Extração de Metadados (Frontmatter)**:
    *   Captura Título, Data, Autores, Categorias e Tags.
    *   **Imagem de Destaque**: Busca inteligente no CSS do post ou na primeira imagem do corpo.
*   **Limpeza de Conteúdo**:
    *   Converte caminhos de domínios de teste (`stackstaging.com`) para caminhos locais.
    *   Trata caracteres especiais e quebras de linha para evitar erros no parser do Hugo.
*   **Recuperação de Comentários**:
    *   Localiza a lista histórica de comentários e pingbacks.
    *   Converte o HTML dos comentários para citações Markdown (`>`).
    *   Remove formulários de resposta e links de "Reply" que não funcionam em sites estáticos.

---

## 📊 Resultados da Migração
*   **Integridade**: Relação de **1 para 1** entre os arquivos HTML originais e os arquivos Markdown gerados (164 conteúdos únicos).
*   **Desempenho**: O site agora é servido como arquivos estáticos puros, sem banco de dados.
*   **SEO**: Estrutura de links preservada.

---

## 🚀 Como Manter o Site

### Adicionando Novos Posts
Basta criar um novo arquivo `.md` em `content/posts/` com o frontmatter adequado:
```yaml
---
title: "Meu Novo Artigo"
date: 2026-02-28
authors: ["Seu Nome"]
categories: ["Java"]
tags: ["hugo", "tutorial"]
---
Conteúdo do post em Markdown aqui...
```

### Rodando o Servidor Local
```bash
hugo server
```

### Gerando o Site Final (Deploy)
```bash
hugo
```
Os arquivos para hospedagem serão gerados na pasta `public/`.
