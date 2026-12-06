# Static Checker Ali2026-2

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Repo Size](https://img.shields.io/github/repo-size/luiza-00/atv_compilador)
![I/O](https://img.shields.io/badge/I%2FO-.262%20%E2%86%92%20.LEX%20%2F%20.TAB-informational)
![Status]([https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen)

## 📌 Índice
- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias Utilizadas](#tecnologias)
- [Estrutura de Pastas](#estrutura-de-pastas)
- [Funcionalidades](#funcionalidades)
  - [Entrada e Controle](#entrada-e-controle)
  - [Análise Léxica & Filtros](#analise-lexica)
  - [Tratamento de Codificação & Filtro de 1º Nível](#tratamento-de-codificacao)
  - [Estruturas de Dados, Submáquinas e Pacotes Java](#estruturas-de-dados-e-pacotes-java)
- [Relatórios de Saída (.LEX e .TAB)](#relatorios-de-saida)
- [Como Compilar e Executar](#como-compilar-e-executar)
  - [Via Eclipse IDE](#via-eclipse-ide)
  - [PowerShell (Windows)](#powershell-windows)
  - [Prompt de Comando (CMD - Windows)](#prompt-de-comando-cmd---windows)
  - [Terminal (Linux / macOS)](#terminal-linux--macos)

<a id="sobre-o-projeto"></a>
## 📌 Sobre o Projeto
O projeto presente neste repositório trata-se da versão final do **Static Checker** para a linguagem **Ali2026-2**, desenvolvido em Java para fins avaliativos da disciplina de Compiladores do curso de Engenharia de Software da Universidade Católica do Salvador (UCSal). 

A linguagem **Ali2026-2** é baseada em parte da especificação da linguagem C. O Static Checker realiza o processamento completo do código-fonte (arquivos `.262`), executando a filtragem de caracteres inválidos (1º nível), normalização, tokenização, gerenciamento da Tabela de Símbolos, rastreamento de contexto sintático/tipos e a estruturação das submáquinas baseadas na gramática simplificada de Wirth.

<a id="tecnologias"></a>
## ✔️ Tecnologias Utilizadas
- **Linguagem:** Java 17 ou superior (compatível com Java 11+);
- **Ambiente de Execução:** Java Virtual Machine (JVM) / CLI (Command Line Interface);
- **Ferramentas de Compilação:** `javac`, `jar` (Standard JDK Tools) ou Eclipse IDE.

<a id="estrutura-de-pastas"></a>
## 📁 Estrutura de Pastas do Projeto

O projeto contém **16 classes Java** distribuídas em 6 pacotes funcionais:

```text
.
├── src/
│   ├── principal/       # Classe de entrada (Main.java) e interface CLI
│   ├── leitura/         # Leitura de arquivos .262 com controle de codificação (LeitorTextoFonte.java)
│   ├── lexico/          # Filtro de 1º nível e tokenização (AnalisadorLexico, Atomo, CodAtomo)
│   ├── tabelas/         # Tabela de Reservados e Tabela de Símbolos (TabelaReservados, TabelaSimbolos, EntradaSimbolo)
│   ├── sintatico/       # Controlador, submáquinas SUB01–SUB04 e exceções (Controlador, FluxoAtomos, ResultadoAnalise, Submaquina, ErroSintaticoException)
│   └── relatorio/       # Exportação dos relatórios .LEX e .TAB (CabecalhoRelatorio, ReLexico, ReTabela)
├── bin/                 # Bytecodes compilados (.class) - gerado automaticamente na compilação
├── StaticChecker.jar    # Executável autocontido pronto para entrega
└── README.md            # Documentação principal do repositório
```

<a id="funcionalidades"></a>
## 🔨 Funcionalidades

<a id="entrada-e-controle"></a>
### 1. Entrada e Controle
- **Leitura de arquivo fonte:** Aceita um único arquivo de texto por execução, exigindo a extensão `.262`;
- **Parâmetro flexível:** Recebe o nome do arquivo (ou caminho completo) via argumento CLI ou entrada interativa, com ou sem a extensão `.262`, localizando-o automaticamente no sistema de arquivos;
- **Operação syntax-driven:** Atua como programa principal, inicializando as estruturas de dados, coordenando as chamadas ao analisador léxico e acompanhando o contexto e os tipos dos identificadores.

<a id="analise-lexica"></a>
### 2. Análise Léxica e Filtros
- **Tokenização unitária e case-insensitive:** Lê o código caractere a caractere, forma um átomo por chamada e converte todos os lexemas fora de literais para caixa alta antes do reconhecimento e armazenamento;
- **Limpeza de espaços e comentários:** Descarta espaços em branco, tabulações e quebras de linha (filtrando repetições), além de ignorar comentários de linha (`// ...`) e de bloco (`/* ... */`) mantendo a contagem exata das linhas do arquivo original;
- **Máximo comprimento e truncagem:** Aplica o critério do maior comprimento possível e limita cada átomo a no máximo **30 caracteres válidos**, descartando o excedente até o próximo delimitador e garantindo a integridade estrutural do token truncado (como fechamento de `stringConst` e validade de `realConst`).

<a id="tratamento-de-codificacao"></a>
### 3. Tratamento de Codificação e Filtro de 1º Nível
- **Leitura Resiliente (`ISO-8859-1`):** O leitor realiza a decodificação dos arquivos fontes preservando a integridade do fluxo de entrada sem interromper a execução por acentuação em comentários ou strings;
- **Filtro de 1º Nível:** Conforme a especificação da linguagem, caracteres fora do alfabeto da **Ali2026-2** são desconsiderados na formação dos átomos sem gerar erro de execução e sem atuar como delimitador, permitindo que a montagem do token continue normalmente.

<a id="estruturas-de-dados-e-pacotes-java"></a>
### 4. Estruturas de Dados, Submáquinas e Pacotes Java

| Pacote | Classes | Responsabilidade |
| :--- | :--- | :--- |
| `principal` | `Main` | Ponto de entrada, recepção de parâmetros CLI/console e coordenação do fluxo de análise. |
| `leitura` | `LeitorTextoFonte` | Leitura em buffer dos arquivos `.262` em `ISO-8859-1` e contagem de linhas. |
| `lexico` | `AnalisadorLexico`, `Atomo`, `CodAtomo` | Aplicação do Filtro de 1º Nível, reconhecimento dos átomos e categorização (`Axx`, `Bxx`, `Cxx`). |
| `tabelas` | `TabelaReservados`, `TabelaSimbolos`, `EntradaSimbolo` | Tabela fixa de Palavras/Símbolos Reservados e manutenção da Tabela de Símbolos unificada. |
| `sintatico` | `Controlador`, `FluxoAtomos`, `ResultadoAnalise`, `Submaquina`, `ErroSintaticoException` | Gerenciamento do fluxo de átomos, atribuição de tipos, submáquinas (`SUB01`–`SUB04`) e exceções sintáticas. |
| `relatorio` | `CabecalhoRelatorio`, `ReLexico`, `ReTabela` | Formatação do cabeçalho da equipe (`EQ01`) e gravação dos arquivos `.LEX` e `.TAB`. |

- **Arquitetura de Submáquinas (`Submaquina.java`):** Alinhada aos **4 não terminais** da gramática simplificada de Wirth:
  - `PROGRAMA` (`SUB01`) $\rightarrow$ `FileProgram`
  - `COMANDOS` (`SUB02`) $\rightarrow$ `Command`
  - `EXPRESSAO_LOGICA` (`SUB03`) $\rightarrow$ `LogicalExp`
  - `EXPRESSAO_ARITMETICA` (`SUB04`) $\rightarrow$ `AritmExp`
- **Tabela de Palavras e Símbolos Reservados:** Estrutura fixa pré-carregada com as palavras-chave (`A01`–`A26`) e os símbolos reservados (`B01`–`B22`) da linguagem.
- **Tabela de Símbolos (`.TAB`):** Registra exclusivamente identificadores e constantes (`C01`–`C07`) com endereço/índice único por símbolo, mantendo os 7 atributos exigidos:
  - Número da entrada, código do átomo e lexeme (limitado aos 30 primeiros caracteres válidos);
  - Quantidade de caracteres válidos antes e depois da truncagem;
  - Tipo do símbolo em sigla de 2 caracteres (`FP`, `IN`, `ST`, `CH`, `BL`, `VD`, `AF`, `AI`, `AS`, `AC` ou `AB`);
  - Registro das 5 primeiras linhas de ocorrência (contabilizando linhas de comentários na numeração).

<a id="relatorios-de-saida"></a>
## 📄 Relatórios de Saída (.LEX e .TAB)

Ao processar um arquivo fonte `.262` (exemplo: `programa.262`), o analisador gera dois arquivos no mesmo diretório do arquivo original:

1. **`programa.LEX`**: Registra a sequência ordenada de todos os átomos encontrados, exibindo o lexema, o código da categoria (`Axx`, `Bxx`, `Cxx`), o índice na Tabela de Símbolos (quando aplicável) e a linha de ocorrência.
2. **`programa.TAB`**: Apresenta a Tabela de Símbolos final após a análise, listando todos os identificadores/constantes armazenados e seus 7 atributos detalhados.

<a id="como-compilar-e-executar"></a>
## 🚀 Como Compilar e Executar

### Pré-requisitos
- JDK 11 ou superior instalado e configurado na variável de ambiente `PATH`.

<a id="via-eclipse-ide"></a>
### 🧩 Gerar Executável via Eclipse IDE
1. Se tiver limpado a pasta `bin/`, pressione **`F5`** (*Refresh*) no projeto e execute **`Project -> Clean...`** para recompilar todas as 16 classes.
2. Execute `src/principal/Main.java` uma vez (**`Run As -> Java Application`**) para registrar a configuração de execução.
3. Clique com o botão direito no projeto **`SC-Ali2026-2` $\rightarrow$ `Export...` $\rightarrow$ `Java` $\rightarrow$ `Runnable JAR file`**.
4. Selecione **`Main - SC-Ali2026-2`** em *Launch configuration*, defina o destino como **`StaticChecker.jar`**, mantenha **`Extract required libraries into generated JAR`** marcado e clique em **`Finish`**.

<a id="powershell-windows"></a>
### 🛠️ Execução via PowerShell (Windows)

#### 1. Compilar os arquivos fontes
```powershell
Remove-Item -Recurse -Force bin -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path bin | Out-Null
javac -encoding UTF-8 -d bin -sourcepath src (Get-ChildItem -Recurse src/*.java).FullName
```

#### 2. Gerar o arquivo executável (`StaticChecker.jar`)
```powershell
jar cfe StaticChecker.jar principal.Main -C bin .
```

#### 3. Executar o Static Checker
```powershell
# Execução utilizando o arquivo JAR (informando o nome com ou sem extensão)
java -jar StaticChecker.jar caminho/para/seu_arquivo.262

# Ou execução direta a partir dos arquivos compilados
java -cp bin principal.Main caminho/para/seu_arquivo
```

<a id="prompt-de-comando-cmd---windows"></a>
### 🛠️ Execução via Prompt de Comando (CMD - Windows)

#### 1. Compilar os arquivos fontes
```cmd
if exist bin rmdir /s /q bin
mkdir bin
javac -encoding UTF-8 -d bin -sourcepath src src\principal\Main.java
```

#### 2. Gerar o arquivo executável (`StaticChecker.jar`)
```cmd
jar cfe StaticChecker.jar principal.Main -C bin .
```

#### 3. Executar o Static Checker
```cmd
java -jar StaticChecker.jar caminho\para\seu_arquivo.262
```

<a id="terminal-linux--macos"></a>
### 🛠️ Execução via Terminal (Linux / macOS)

#### 1. Compilar os arquivos fontes
```bash
rm -rf bin && mkdir bin
javac -encoding UTF-8 -d bin -sourcepath src $(find src -name "*.java")
```

#### 2. Gerar o arquivo executável (`StaticChecker.jar`)
```bash
jar cfe StaticChecker.jar principal.Main -C bin .
```

#### 3. Executar o Static Checker
```bash
java -jar StaticChecker.jar caminho/para/seu_arquivo.262
```
