# Carteira Virtual

Trabalho T1 da disciplina DS151 – Desenvolvimento para Dispositivos Móveis (UFPR).

Aplicativo Android de carteira virtual que usa a Awesome API para comprar e vender moedas pela cotação em tempo real. As moedas são Real, Dólar, Euro, Bitcoin e Ethereum, e o valor em cada uma fica guardado no aparelho.

## Funcionalidades

- **Tela inicial:** mostra o saldo em R$ e dá acesso às ações Depositar, Listar recursos e Converter recursos.
- **Depósito:** soma um valor em R$ ao saldo e grava no banco local.
- **Listar recursos:** lista todas as moedas com o nome e o valor guardado em cada uma.
- **Converter recursos:** converte um valor de uma moeda para outra pela cotação atual. Mostra uma ProgressBar durante a consulta e avisa quando falta saldo na moeda de origem.

Os valores aparecem com 2 casas decimais para Real, Dólar e Euro e com 8 casas para Bitcoin e Ethereum.

## Tecnologias

- Kotlin com Views em XML (minSdk 29)
- SQLite com `DBHelper` e DAO para guardar os saldos
- Retrofit 2.9.0 com converter-gson e corrotinas
- [Awesome API](https://docs.awesomeapi.com.br/) para as cotações

## Como rodar

1. Clone o repositório:
   ```bash
   git clone https://github.com/joaozanini/Carteira-Virtual-Mobile.git
   ```
2. Abra a pasta no Android Studio e espere o Gradle sincronizar.
3. Rode em um emulador ou celular com Android 10 (API 29) ou superior, com acesso à internet.

## Integrantes

- Lucas Sarnacki Guiraud – GRR20241773
- Felipe Matheus Laskos – GRR20241326
- João Vitor Zanini Pedro – GRR20242373

## Repositório

https://github.com/joaozanini/Carteira-Virtual-Mobile
