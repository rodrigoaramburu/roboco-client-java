# Roboco PHP Client

Cliente para o o projeto https://github.com/rodrigoaramburu/roboco.


## Instalar a biblioteca via maven

```
<dependency>
    <groupId>roboco</groupId>
    <artifactId>roboco-client</artifactId>
    <version>0.2.0</version>
</dependency>
```

## Exemplo de uso 

```java
RobocoClient cliente = new RobocoClient("roderico");

while(!cliente.isFinish()){
    cliente.robotMove();
}
```

### Métodos disponíveis 

### robotMove()

Move o robo um espaço para frente.

### robotTurnLeft()

Vira o robo para a esquerda.

### robotTurnRight()

Vira o robo para a direita.

### robotScan(Direction)

Escaneia o ambiente em uma direção informada. Retorna `true` se espaço está vazio ou false caso contrário.

### isFinish()

Retorna `true` se o nível foi finalizado e `false` caso contrário.

### disconnect()

Desconecta o cliente do host.