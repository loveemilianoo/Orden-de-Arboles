# Árbol de expresiones

Programa que recibe una expresión matemática y muestra su árbol binario, su recorrido en posorden y su plan de ejecución.

Equipo: Hernández Díaz Richard, Gael González Méndez, Emiliano Hidalgo Gasca
Materia: Compiladores, profesor Felipe Camacho Mejia

## Cómo se usa

1. Ejecuta el programa.
2. Escribe una expresión y presiona **OK**.
3. Se abre el **plan de ejecución**. Al cerrarlo, aparece la ventana con el árbol.
4. Con los botones puedes volver a ver el **plan de ejecución** o el **posorden**.

Operadores permitidos: `+ - * / ^ div mod` y paréntesis. Las variables son letras (`a`, `x1`) y los números pueden tener decimales.

## Vistas

### 1. Ventana para ingresar la expresión
![Ventana para ingresar la expresión](images/Imagen-01.png)

### 2. Plan de ejecución
![Plan de ejecución](images/Imagen-02.png)

### 3. Árbol de la expresión
![Árbol de la expresión](images/Imagen-03.png)

### 4. Recorrido en posorden
![Recorrido en posorden](images/Imagen-04.png)

## Pruebas

### Prueba 1

**Expresión:** a + b \* c - d / e + f ^ g \* h - ( i + j ) \* ( k - l ) / m


#### 1. Ventana para ingresar la expresión
![Ventana para ingresar la expresión](images/Imagen-05.png)

#### 2. Plan de ejecución
![Plan de ejecución](images/Imagen-06.png)

#### 3. Árbol de la expresión
![Árbol de la expresión](images/Imagen-07.png)

#### 4. Recorrido en posorden
![Recorrido en posorden](images/Imagen-08.png)

### Prueba 2

**Expresión:** a \* b + ( c - d ) / 2


#### 1. Ventana para ingresar la expresión
![Ventana para ingresar la expresión](images/Imagen-09.png)

#### 2. Plan de ejecución
![Plan de ejecución](images/Imagen-10.png)

#### 3. Árbol de la expresión
![Árbol de la expresión](images/Imagen-11.png)

#### 4. Recorrido en posorden
![Recorrido en posorden](images/Imagen-12.png)