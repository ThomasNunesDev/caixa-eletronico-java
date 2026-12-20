# Caixa Eletrônico em Java

Simulador de caixa eletrônico que roda no console, feito em Java para praticar lógica de programação: menus, estruturas de repetição, condicionais e validação de dados.

## Funcionalidades

- **Login com senha**: até 3 tentativas; após errar todas, o cartão é bloqueado e o programa encerra.
- **Ver saldo**: exibe o saldo formatado em reais.
- **Depositar**: aceita valores maiores que zero (inclusive centavos).
- **Sacar**: valida valor positivo, limite por saque, saldo suficiente e múltiplos de R$ 5. Mostra quantas cédulas de cada valor serão entregues.
- **Extrato**: lista todas as movimentações da sessão e o saldo atual.
- **Menu em loop**: o programa continua até o usuário escolher sair.

## Exemplo de uso

```
Digite a senha (tentativa 1 de 3): 1234

===== CAIXA ELETRÔNICO =====
1 - Ver saldo
2 - Depositar
3 - Sacar
4 - Ver extrato
0 - Sair
Escolha uma opção: 3
Valor do saque (apenas valores inteiros): R$ 285
Saque realizado! Cédulas entregues:
2 x R$ 100
1 x R$ 50
1 x R$ 20
1 x R$ 10
1 x R$ 5
```

## Como executar

**Pré-requisito:** Java JDK 11 ou superior instalado.

```bash
# 1. Clone o repositório
git clone https://github.com/SEU-USUARIO/NOME-DO-REPOSITORIO.git
cd NOME-DO-REPOSITORIO

# 2. Compile
javac CaixaEletronico.java

# 3. Execute
java CaixaEletronico
```

Também é possível abrir o projeto no VS Code e executar pelo botão **Run**.

**Senha padrão:** `1234`

## Regras de negócio

| Regra | Valor |
|---|---|
| Tentativas de senha | 3 |
| Limite por saque | R$ 1.000 |
| Saque | Apenas múltiplos de R$ 5 |
| Cédulas disponíveis | R$ 100, 50, 20, 10 e 5 |

## Conceitos praticados

- `Scanner` para entrada de dados
- `for` com `break` (tentativas de login)
- `do while` (menu que executa ao menos uma vez)
- `switch` / `case`
- `if / else if / else` com validações encadeadas
- Operadores `/` e `%` (cálculo de cédulas)
- Constantes com `final`
- Formatação de texto com `printf` e `String.format`

## Limitações conhecidas e melhorias futuras

- [ ] Tratamento de entrada inválida com `try/catch` (hoje, digitar letras onde se espera número encerra o programa com erro)
- [ ] Refatorar com classes (`Conta`) e métodos
- [ ] Permitir que o usuário cadastre a própria senha
- [ ] Salvar saldo e extrato em arquivo
- [ ] Suporte a múltiplas contas

## Autor

**Thomas Nunes**
[LinkedIn](https://www.linkedin.com/in/thomas-nunesdev/) 
