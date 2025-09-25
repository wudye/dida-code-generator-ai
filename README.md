# A full stack project is to generate the whole codes and demo pages by ai
# Backend monolithic version:

- 
- Api gateway: spring gateway
- services communite: spring cloud openfeign + gRPC
- circuit breaking and degradation: resillence4j
- mointering and visulization: prometheus, grafana

# core tech stacks
| tech type  |  tech select | version | description |
|---------|---------|------|------|
| base frame | Spring Boot | 3.4.5 | bash framework|
| database | MySQL | 8.x | relational |
| connect pool | HikariCP | 1.2.24 | database connect pool |
| ORM FRAMEWORK | JPA(Hibernate) | 3.5.5 | persistence api |
| cache | Redis | latest | distribational cache |
| ratelimit | redission | - |  redission lib |
| file save | MINIO | - | distribute save service |
| AI | Langchain4j | - | all |
| Tools | Hutool | 5.8.40 | Java tools |
| monitering | prometheus | latest | API, Host monitor |
| visulization  | grafana | latest | for prometheus |
| containerization | Docker | - |  |
| test | junit | latest | inner test |
| test | postman | latest | api test |
| communicate | kafka | latest | api message communicate |
|  openapi | swagger3 | latest | api document |
|  fault tolerance | resillence4j |latest| circuitbreaker and retry|





##    frontend: vue

