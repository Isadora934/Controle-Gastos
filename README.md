# Trabalho final - Orientação a Objetos

O repositório presente tem como intuito a documentação do trabalho final da matéria de Orientação a Objetos. Será necessário para que os integrantes do grupo gerenciem as atualizações do código, a apresentação e a organização. Estarão inseridos o enunciado do trabalho, o relatório e os diagramas UML.

## Projeto
Neste trabalho, o grupo deve desenvolver, em Java, um aplicativo de auxílio ao controle de gastos de uma pessoa. O programa deve registrar as entradas (receitas) e as saídas (despesas) de uma conta, classificar cada uma delas em um plano de contas simplificado, manter o saldo sempre atualizado e emitir o extrato.

## Compilar e executar

O projeto usa JDK 17 ou superior e Maven 3.9 ou superior. Não há dependências de bibliotecas externas em tempo de execução.

```bash
mvn clean package
java -jar target/controle-gastos-1.0.0.jar
```

O JAR executável é criado em `target/controle-gastos-1.0.0.jar`.

### Abrir em uma IDE

Abra ou importe a pasta raiz deste repositório como um projeto Maven (por meio do `pom.xml`) no IntelliJ IDEA, Eclipse ou outra IDE com suporte a Maven. Configure um JDK 17 ou superior e aguarde a IDE importar o projeto. Não é necessário usar os arquivos `.iml` do IntelliJ.

### Compilar sem Maven (Linux/macOS)

Com apenas um JDK 17 ou superior instalado, também é possível compilar diretamente:

```bash
mkdir -p out
find "Trabalho Final OO/src" -name '*.java' -print0 \
  | xargs -0 javac --release 17 -encoding UTF-8 -d out
java -cp out controlegastos.app.Main
```

## Relatório 
No relatório do projeto estarão documentadas as principais decisões de modelagem e a justificativa para a aplicação dos conceitos de Orientação a Objetos (como encapsulamento, herança e polimorfismo). O documento também incluirá os diagramas UML (Classes e Casos de Uso), o detalhamento da divisão de tarefas entre os membros do grupo, as dificuldades técnicas encontradas durante o desenvolvimento e as instruções de compilação e execução do sistema. Ele pode ser acessado no diretório [`Relatório`](https://github.com/Isadora934/Controle-Gastos/blob/main/Relat%C3%B3rio).

## Diagramas UML
Neste diretório (diretorio do uml) estarão armazenados os Diagramas UML que o grupo desenvolveu para modelar o sistema antes da codificação em Java. Eles foram essenciais para planejar as superclasses, subclasses e interfaces do projeto, detalhando a visibilidade dos atributos, as assinaturas dos métodos e os relacionamentos de herança e associação do nosso aplicativo de controle de gastos.

## Autores

| Integrantes | GitHub |
| :--- | :--- |
| **Isadora** | [@Isadora934](https://github.com/Isadora934) |
| **Lana Beatriz** | [@bea-debug](https://github.com/bea-debug) |
