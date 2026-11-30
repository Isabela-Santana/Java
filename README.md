 HEAD
# Weather Alert Monitor — Java & Spring Boot

API REST e dashboard web em Java e Spring Boot para monitorar condições meteorológicas em tempo real via **OpenWeatherMap API**, avaliar regras de alerta climático (`VENTO_FORTE`, `TEMPESTADE`, `VARIAÇÃO_BRUSCA`) e persistir o histórico no **MySQL** via Spring Data JPA.

## Funcionalidades

- Consulta meteorológica por cidade no endpoint `GET /api/weather/check?city={cidade}`.
- Detecção automática de alertas:
  - **Vento severo:** velocidade do vento acima de `15.0 m/s`.
  - **Chuva / Tempestade:** condição principal `Rain` ou `Thunderstorm`.
  - **Variação brusca de temperatura:** diferença igual ou superior a `3.0 °C` em relação à leitura mais recente registrada para a cidade.
- Persistência do histórico climático e dos alertas no MySQL.
- Interface web estática (`src/main/resources/static/index.html`) para consulta e visualização de métricas e alertas.

## Tecnologias

- **Java** & **Spring Boot** (Web, Data JPA)
- **MySQL** (HikariCP connection pool)
- **OpenWeatherMap API** (`RestTemplate`)
- **HTML / CSS / JavaScript** (`fetch` API)

## Configuração e Execução Local

### 1. Banco de dados MySQL

Crie o banco de dados antes de iniciar a aplicação:

```sql
CREATE DATABASE IF NOT EXISTS weather_db;

☕ Jornada Java: 

Repositório dedicado ao meu aprendizado intenso em Java. 
Aqui documento cada passo da minha evolução, desde a lógica pura até a arquitetura de sistemas robustos.

🚀🚀🚀🚀
3ae5170fedcfb6dec90a56cc4b95467090c191b8
