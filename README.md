# JVLabs Commons Library

Biblioteca Java com utilitários comuns para projetos JV Labs.

## 📋 Sobre o Projeto

O **jvlabs-libs-commons** é uma biblioteca de utilitários reutilizáveis desenvolvida para centralizar código comum utilizado em diversos projetos Java da organização JV Labs.

A biblioteca foi projetada para ser **compatível com múltiplas versões do Java** (8, 11, 17 e 21), garantindo que possa ser utilizada em projetos legados e modernos.

## ✨ Funcionalidades

### EncryptionUtils

Utilitários para criptografia, geração de hash e senhas:

- **Geração de Hash MD5**: Métodos para calcular hash MD5 de strings
- **Geração de Senhas Seguras**: Geração de senhas aleatórias com SecureRandom
- **Senha Padrão**: Utilitário para obter hash de senha padrão do sistema

#### Exemplos de Uso

```java
// 1. Gerar hash MD5 de uma senha
String hash = EncryptionUtils.md5("minhaSenha");
// Resultado: "4d186321c1a7f0f354b297e8914ab240"

// 2. Gerar uma senha aleatória segura de 12 caracteres
String senhaAleatoria = EncryptionUtils.gerarSenha(12);
// Resultado: "aB3dE7fG9hJ2" (sempre diferente)

// 3. Obter hash da senha padrão do sistema
String hashPadrao = EncryptionUtils.senhaPadraoParaUser();
// Retorna o hash MD5 de "123456"

// 4. Hash MD5 com implementação alternativa (sistemas legados)
String hashLegado = EncryptionUtils.md5Reventos("  senha  ");
// Remove espaços automaticamente (trim)
```

## 🔧 Requisitos

- **Java**: 8, 11, 17 ou 21
- **Maven**: 3.x ou superior

## 📦 Instalação

### Como Dependência Maven (via Nexus)

A biblioteca está publicada no Nexus da JV Labs. Adicione o repositório e a dependência no seu `pom.xml`:

```xml
<!-- Configurar repositório Nexus -->
<repositories>
    <repository>
        <id>nexus-releases</id>
        <name>JVLabs Nexus Releases</name>
        <url>https://nexus.appjvs.com.br/repository/maven-releases/</url>
    </repository>
</repositories>

<!-- Adicionar dependência -->
<dependencies>
    <dependency>
        <groupId>br.com.jvlabs</groupId>
        <artifactId>jvlabs-libs-commons</artifactId>
        <version>0.0.1</version>
    </dependency>
</dependencies>
```

### Build Local

Para instalar no repositório Maven local:

```bash
mvn clean install
```

### 🚢 Publicar no Nexus

Para publicar uma nova versão no Nexus, consulte o guia completo em **[NEXUS.md](NEXUS.md)**.

Resumo rápido:

1. Configure credenciais no `~/.m2/settings.xml` (veja `settings.xml.example`)
2. Execute o deploy:
   ```bash
   mvn clean deploy
   ```

## 🚀 Como Executar

### Compilar o Projeto

```bash
mvn clean compile
```

### Executar Testes

```bash
# Executar todos os testes
mvn test

# Executar uma classe de teste específica
mvn test -Dtest=EncryptionUtilsTest

# Executar um método de teste específico
mvn test -Dtest=EncryptionUtilsTest#testMd5_senhaSimples
```

### Gerar Javadoc

```bash
mvn javadoc:javadoc
```

O Javadoc será gerado em `target/site/apidocs/`

### Empacotar

```bash
mvn clean package
```

O JAR será gerado em `target/jvlabs-libs-commons-0.0.1.jar`

## 📁 Estrutura do Projeto

```
jvlabs-libs-commons/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/jvlabs/utils/
│   │   │       └── EncryptionUtils.java
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   └── br/com/jvlabs/utils/
│       │       └── EncryptionUtilsTest.java
│       └── resources/
├── pom.xml                    # Configuração Maven + Nexus
├── settings.xml.example       # Exemplo de configuração de credenciais
├── README.md                  # Este arquivo
├── NEXUS.md                   # Guia completo de deploy no Nexus
├── CLAUDE.md                  # Guia para Claude Code
└── .gitignore
```

## 🔒 Considerações de Segurança

### Sobre o MD5

⚠️ **Importante**: O algoritmo MD5 **não é considerado seguro** para armazenamento de senhas em produção moderna. MD5 é vulnerável a ataques de colisão e rainbow tables.

**Para ambientes de produção, considere usar:**
- BCrypt
- Argon2
- PBKDF2
- SCrypt

### SecureRandom

A biblioteca utiliza `SecureRandom` para geração de senhas, garantindo aleatoriedade criptograficamente segura.

## 🧪 Cobertura de Testes

A biblioteca possui **34 testes automatizados** que cobrem:

- ✅ Casos de sucesso
- ✅ Casos de erro e exceções
- ✅ Edge cases (null, empty, valores extremos)
- ✅ Validações de entrada
- ✅ Testes de integração
- ✅ Testes de consistência e aleatoriedade

Execute `mvn test` para verificar todos os testes.

## 🔄 Compatibilidade

### Versões Java Suportadas

- ✅ Java 8
- ✅ Java 11
- ✅ Java 17
- ✅ Java 21

### Estratégia de Compatibilidade

O projeto é compilado com **Java 8** (`source` e `target` = 8), garantindo que:
- Funciona em projetos Java 8 legados
- É totalmente compatível com Java 11, 17 e 21
- Não utiliza recursos de linguagem ou APIs introduzidas após Java 8

## 📝 Adicionando Novas Utilidades

Ao adicionar novos utilitários à biblioteca:

1. **Organize por domínio**: Crie pacotes apropriados sob `br.com.jvlabs.commons.*`
2. **Documente com Javadoc**: Todas as APIs públicas devem ter documentação completa
3. **Mantenha compatibilidade Java 8**: Não use recursos de versões superiores
4. **Escreva testes**: Toda funcionalidade deve ter testes abrangentes
5. **Evite dependências pesadas**: Prefira código auto-contido

## 📄 Licença

Copyright © 2024 JV Labs. Todos os direitos reservados.

## 👥 Contribuindo

Para contribuir com o projeto:

1. Certifique-se de que o código compila com Java 8
2. Escreva testes para todas as novas funcionalidades
3. Execute `mvn test` para garantir que todos os testes passam
4. Documente suas mudanças com Javadoc

## 📞 Suporte

Para questões ou suporte, entre em contato com a equipe JV Labs.

---

**Versão Atual**: 0.0.1
**Última Atualização**: Novembro 2024
