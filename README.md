# Parcial 2 - Fundamentos de Programación

Versión de salón del segundo parcial. Dos programas de consola en Java.

## Problema 1

`src/Problema1.java`

Lee 10 productos (código, nombre, precio y cantidad) en una matriz `String[10][4]`. Después calcula:

- Stock Total
- Productos Agotados
- Mayor Stock
- Codigo Mayor Stock

## Problema 2

`src/Problema2.java`

Menú de la Tienda de Abarrotes La Pequeña. Las opciones están en un arreglo y se muestran con el procedimiento `MostrarMenu(String opciones[])`. La opción se lee con `leerOpcion`, que revisa que no venga vacía, que sea número y que esté entre 1 y 5.

## Cómo correrlo

```
javac -d bin src/*.java
java -cp bin Problema1 < datos_prueba.txt
java -cp bin Problema2
```

## Video

[video/ejecucion.mp4](video/ejecucion.mp4)

## Capturas

![](capturas/01_problema1_captura_datos.png)
![](capturas/02_problema1_resultados.png)
![](capturas/03_problema2_validaciones.png)
![](capturas/04_problema2_opciones_y_salida.png)
