---
link: /2018/12/20/java-continua-livre-e-gratis/
title: Java Continua Livre (e Grátis)
date: '2018-12-20'
author: elder-moraes
description: Com as mudanças recentes na distribuição e suporte da JDK da Oracle,
  há uma incerteza sobre os direitos de utilizar a JDK Oracle x builds do OpenJDK
  da Oracle x builds do OpenJDK de outros provedores. Também há considerações sobre
  atualizações gratuitas, e (novos e existentes) modelos de suporte disponíveis por
  vários vendedores para serem considerados. Esse documento tem uma versão curta e
  uma ve
tags: adopt a jsr, Java, JCP, SouJava
layout: post
---

Com as mudanças recentes na distribuição e suporte da JDK da Oracle, há uma incerteza sobre os direitos de utilizar a JDK Oracle x builds do OpenJDK da Oracle x builds do OpenJDK de outros provedores. Também há considerações sobre atualizações gratuitas, e (novos e existentes) modelos de suporte disponíveis por vários vendedores para serem considerados. Esse documento tem uma <a href="https://docs.google.com/document/d/1qKmU9Jfa3exLMYkgaERbzntGhmpYGf5V7pPcgKj03ds/edit#heading=h.sw5vtg4mh4gn">versão curta</a> e uma <a href="https://docs.google.com/document/d/1qKmU9Jfa3exLMYkgaERbzntGhmpYGf5V7pPcgKj03ds/edit#heading=h.juf8rwtmbgo">versão muito mais longa</a> com todos os detalhes.


<ul>
<li><a href="https://medium.com/@javachampions/java-is-still-free-c02aef8c9e04" target="_blank" rel="noopener">Post original dos Java Champions</a></li>
<li><a href="https://docs.google.com/document/d/1qKmU9Jfa3exLMYkgaERbzntGhmpYGf5V7pPcgKj03ds/edit#" target="_blank" rel="noopener">Documento traduzido pelo SouJava</a></li>
<li><a href="https://docs.google.com/document/d/1RYaH8vqOOR5vK1tso_SqzREOe0Q8rDLPlSKaKNXaHWE/edit" target="_blank" rel="noopener">Documento em espanhol traduzido por @aalmiray</a></li>
</ul>
(Tradução por @leomrlima, @otaviojava, @elderjava, @brjavaman da <a href="https://medium.com/@javachampions/java-is-still-free-c02aef8c9e04">versão 1.0.0</a> às HIJ)


<h1>Versão Curta</h1>
Você ainda consegue ter a JDK da Oracle, builds do OpenJDK da Oracle e builds do OpenJDK de outros provedores de graça (e de forma livre – veja o quadro e o resto desta seção para as nuances disso). Isso é possível porque múltiplos provedores oferecem implementações da especificação do Java SE.


<table>
<tbody>
<tr>
<td><b>Java SE / OpenJDK / Build do OpenJDK da Oracle / JDK da Oracle</b><br>
A comunidade do <a href="http://openjdk.java.net/"><b>OpenJDK</b></a> cria e mantém a Implementação de Referência (Reference Implementation (RI)) código-aberto (GPLv2+CE) da Especificação do <b>Java SE</b> como governado pelo <a href="https://www.jcp.org/">Java Community Process</a> (JCP) e que é definido como uma Java Specification Request (JSR) guarda-chuva para cada release futuro.<br>
Existem implementações do Java SE de diversos provedores (como Azul, Eclipse, IBM, Red Hat, Oracle, SAP, e outros), o mais comum sendo o <b>JDK da Oracle (Oracle JDK)</b>.<br>
<b>Oracle JDK 8</b> está no <a href="https://blogs.oracle.com/java-platform-group/end-of-public-updates-is-a-process%2c-not-an-event">processo</a> de <i>“Fim de Atualizações Públicas”</i> o que significa que não haverá mais atualizações gratuitas para fins comerciais ao final de Janeiro de 2019. Porém, desde o Java SE 9, a Oracle está disponibilizando também o <a href="http://jdk.java.net/"><b>builds OpenJDK</b></a> que são livres para uso comercial, e há também builds gratuitos do <b>OpenJDK</b> de outras empresas como <a href="https://adoptopenjdk.net/">AdoptOpenJDK</a>, Azul, IBM, Red Hat, Linux distros e outros.<br>
Essas empresas provaram que suas implementações atendem a todos os requisitos da especificação  Java SE ao passarem pelos testes de Technology Compatibility Kit (TCK).</td>
</tr>
</tbody>
</table>
Para o futuro, há várias opções para conseguir um JDK. Vamos focar no Java SE 8 (que será válido até o fim das atualizações públicas, assim como as versões anteriores), e o Java SE 11 que será a primeira versão Long Term Support (LTS) a ser lançada sob a nova cadência de versões.


<h2>Continuando com o Java SE 8</h2>
Algumas pessoas querem continuar utilizando o Java SE 8 por vários motivos.


<ol>
<li>Oracle proverá atualizações públicas do Oracle JDK 8 até, pelo menos, Dezembro de 2020, para uso em computador pessoal e Janeiro de 2019 para uso comercial. Depois disso, os usuários podem ou ir para o plano pago ou utilizar o binário de Java SE 8 / OpenJDK 8 de outra empresa.
<ol>
<li>Você pode também continuar utilizando o Oracle JDK 8 por tempo indefinido<i>sem updates</i>.</li>
</ol>
</li>
<li>Caso você <b>não esteja </b>utilizando o Oracle JDK 8, então o seu atual provedor de Java SE 8 / OpenJDK 8 proverá atualizações de maneira grátis e/ou planos de suportes pagos para você escolher.</li>
</ol>
 


<table>
<tbody>
<tr>
<td><b>EU QUERO UMA VERSÃO GRÁTIS ($) E LIVRE (PARA USO) DO JAVA SE 8, QUAL EU ESCOLHO?</b><br>
Se você quer atualizações do Java SE 8 depois de Janeiro/2019, você pode utilizar uma distribuição binária do OpenJDK de algum provedor do OpenJDK, por exemplo com distribuições Linux, <a href="https://adoptopenjdk.net/">AdoptOpenJDK</a>, <a href="https://www.azul.com/products/zulu-enterprise/">Azul</a>, <a href="https://www.ibm.com/marketplace/support-for-runtimes">IBM</a>, <a href="https://jdk.java.net/">Oracle</a>, <a href="https://access.redhat.com/articles/1299013">Red Hat</a>, e outros.</td>
</tr>
</tbody>
</table>
<h2>Usando  Java SE 11 (LTS)</h2>
Você tem várias opções. Leia com atenção, em especial dado que o Oracle JDK está mudando a partir do Java SE 11.


<ol>
<li><a href="https://blogs.oracle.com/java-platform-group/oracle-jdk-releases-for-java-11-and-later">A partir do Java SE 11, a Oracle passa a fornecer seu próprio JDK (baseado no OpenJDK)</a> através de:
<ol>
<li><a href="http://jdk.java.net/"><i>Binários OpenJDK da Oracle</i></a><i> – </i>sob licença Open Source existente GPLv2+CE, e</li>
<li><a href="http://www.oracle.com/technetwork/java/javase/downloads/index.html"><i>Oracle JDK</i></a> – Sob uma licença comercial paga (mas gratuita para desenvolvimento), para aqueles que não desejem utilizar a GPLv2+CE, ou que estejam utilizando o Oracle JDK com um produto ou serviço da Oracle.</li>
</ol>
</li>
</ol>
<b>NOTA: </b>A Oracle planeja fornecer atualizações para seus Binários do OpenJDK por duas atualizações trimestrais e posteriormente <a href="https://blogs.oracle.com/java-platform-group/update-and-faq-on-the-java-se-release-cadence">migrar os usuários para a próxima versão</a>, a cada seis meses (incluindo a versão LTS)


<ol>
<li>Você também pode utilizar as distribuições binárias do Java SE / OpenJDK de diversos outros fornecedores, incluindo distribuições Linux,  <a href="https://adoptopenjdk.net/">AdoptOpenJDK</a>, <a href="https://www.azul.com/products/zulu-enterprise/">Azul</a>, <a href="https://www.ibm.com/marketplace/support-for-runtimes">IBM</a>, <a href="https://jdk.java.net/">Oracle</a>, <a href="https://access.redhat.com/articles/1299013">Red Hat</a>, e outros. . Isso inclui atualizações por períodos variados, dependendo se é uma versão LTS ou não.</li>
</ol>
<table>
<tbody>
<tr>
<td><b>EU QUERO O JAVA SE 11+ GRÁTIS ($) E LIVRE (PARA USO), O QUE ESCOLHO? </b>
<ol>
<li>Use o <a href="http://jdk.java.net/">binário Oracle OpenJDK</a> sob a licença Open Source (GPLv2+CE) e siga a cadência de seis meses para cada versão  <b>OU </b></li>
<li>Use um binário OpenJDK de um fornecedor alternativo, por exemplo, distribuições Linux,  <a href="https://adoptopenjdk.net/">AdoptOpenJDK</a>, <a href="https://www.azul.com/products/zulu-enterprise/">Azul</a>, <a href="https://www.ibm.com/marketplace/support-for-runtimes">IBM</a>, <a href="https://access.redhat.com/articles/1299013">Red Hat</a>, e outros.</li>
</ol>
</td>
</tr>
</tbody>
</table>
<h2>Suporte Pago</h2>
A Oracle planeja fornecer suporte pago para o Oracle JDK 8 até pelo menos 2025 e para o Oracle JDK 11 até pelo menos 2026 (<a href="http://www.oracle.com/technetwork/java/javase/eol-135779.html">detalhes</a>).  Existem uma variedade de <a href="https://docs.google.com/document/d/1nFGazvrCvHMZJgFstlbzoHjpAVwv5DEdnaBr_5pKuHo/edit?disco=AAAACH6GpHM&amp;ts=5b8ffe04#heading=h.xn49s5cqkp4j">opções de suporte</a> para binários Java SE / OpenJDK 8 e 11 de fornecedores como Azul, IBM, Red Hat, e outros.<br>
 


<h1>A Versão Longa</h1>
A versão longa e detalhada do documento será postada uma vez que estiver completamente traduzida.



---
### Comentários Antigos (WordPress)

> **Clayton Passos (@cknp)** (December 21, 2018 at 11:32 am)
>
> Tem  a openJ9 também 😀 https://www.eclipse.org/openj9/


