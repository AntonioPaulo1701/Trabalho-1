# 🦁 Zoológico — Programação Orientada a Objetos em Java

Exercício de **POO em Java** que modela uma hierarquia de animais de zoológico aplicando classe abstrata, herança e polimorfismo.

## 🎯 Conceitos aplicados

- **Classe abstrata** — `Animal` define os atributos comuns e obriga as subclasses a implementarem seu próprio comportamento.
- **Encapsulamento** — atributos privados acessados por *getters* e *setters*.
- **Herança** — `Cachorro`, `Gato` e `Leao` estendem `Animal` e adicionam atributos próprios (raça, cor, tamanho da juba).
- **Polimorfismo** — os métodos abstratos `emitirSom()` e `alimentar()` são implementados de forma diferente em cada subclasse.

## 🧬 Estrutura

```
Animal/src/Animal/
├── Animal.java      # classe abstrata: nome, idade, peso, habitat
├── Cachorro.java    # + raça
├── Gato.java        # + cor
├── Leao.java        # + tamanho da juba
└── Zoologico.java   # classe main: instancia e exibe os animais
```

```
        Animal (abstract)
        ├── emitirSom()   : abstract
        └── alimentar()   : abstract
              │
    ┌─────────┼─────────┐
 Cachorro    Gato      Leao
```

## ▶️ Como executar

```bash
cd Animal/src
javac Animal/*.java
java Animal.Zoologico
```

## 📚 Contexto

Atividade acadêmica do curso de **Análise e Desenvolvimento de Sistemas** — CEUB.
