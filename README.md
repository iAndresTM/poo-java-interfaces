# Interfaces en Java – Ejemplo con Criaturas Marinas 🐬🐙

Este ejemplo demuestra cómo utilizar **interfaces en Java** junto con **clases abstractas** para modelar diferentes comportamientos en objetos.

En el programa se representan **criaturas marinas** como un **delfín** y un **pulpo**, las cuales pueden realizar diferentes acciones:

- Nadar
- Comunicarse
- Alimentarse

Para lograr esto se utilizan varios conceptos importantes de la **Programación Orientada a Objetos (POO)**:

- Abstracción  
- Herencia  
- Interfaces  
- Polimorfismo  

---

# ¿Qué es una Interface en Java? 🧩

Una **interface** es una estructura que define un conjunto de **métodos que una clase debe implementar**.

Funciona como un **contrato**: cualquier clase que implemente la interface está obligada a proporcionar la implementación de sus métodos.

Una interface **no contiene lógica de negocio por defecto**, sino que define **qué acciones deben existir**, dejando que las clases decidan **cómo se ejecutan**.

Ejemplo conceptual:

```java
public interface Comunicable {
    void comunicarse();
}
```
Cualquier clase que implemente esta interface **debe implementar el método `comunicarse()`**.
# Interfaces utilizadas en el proyecto

En el ejemplo se utilizan dos interfaces que representan comportamientos de las criaturas marinas.

## Interface Alimentar

Define el comportamiento relacionado con la alimentación.
````java
public  interface  Alimentar {  
  void  alimentar();  
}
````

Cualquier clase que implemente esta interface deberá definir **cómo se alimenta la criatura**.

----------

## Interface Comunicable

Define el comportamiento de comunicación entre criaturas.
````java
public  interface  Comunicable {  
  void  comunicarse();  
}
````

Esto obliga a las clases que la implementen a **definir su forma de comunicarse**.

----------

# Clase abstracta utilizada

## CriaturasMarinas

En el programa se crea una **clase abstracta** que representa el concepto general de una criatura marina.
```java
public  abstract  class  CriaturasMarinas {  
  String  nombre;  

  public  CriaturasMarinas(String  nombre){  
  this.nombre  =  nombre;  
 }  
  
  abstract  void  nadar();  
}
```

Esta clase define:

-   Un **atributo común** (`nombre`)
    
-   Un **constructor**
    
-   Un **método abstracto** (`nadar()`)
    

El método abstracto **obliga a las clases hijas a implementar su propia forma de nadar**.

----------

# Implementación de las Interfaces

Las clases **Delfin** y **Pulpo** heredan de `CriaturasMarinas` e implementan las interfaces `Comunicable` y `Alimentar`.

Esto significa que deben implementar obligatoriamente:

-   `nadar()`
    
-   `comunicarse()`
    
-   `alimentar()`
    



## Clase Delfin

Representa un delfín que puede nadar, comunicarse y alimentarse.

Conceptos aplicados:

-   Herencia
    
-   Implementación de interfaces
    
-   Sobrescritura de métodos
    

Ejemplo de comportamiento:

-   Nada moviendo su cola
    
-   Se comunica mediante sonidos
    
-   Se alimenta con peces

## Clase Pulpo

Representa un pulpo que también puede nadar, comunicarse y alimentarse, pero de una manera distinta al delfín.

Atributos adicionales:

-   `tentaculos`
    

Ejemplo de comportamiento:

-   Nada usando sus tentáculos
    
-   Se comunica moviendo sus tentáculos
    
-   Se alimenta con algas marinas
    

Esto demuestra cómo **diferentes clases pueden implementar el mismo comportamiento de formas distintas**.

# Clase Principal

En la clase principal se crean los objetos y se ejecutan sus comportamientos.
```java
Delfin  delfin  =  new  Delfin("Dulphy");  
Pulpo  pulpo  =  new  Pulpo("Pol", 12);
```
Luego se llaman sus métodos:

-   `nadar()`
    
-   `alimentar()`
    
-   `comunicarse()`
    

Esto muestra cómo cada objeto ejecuta su **propia implementación del comportamiento**.

# Conceptos de POO aplicados

## Abstracción

Se logra mediante:

-   La **clase abstracta `CriaturasMarinas`**
    
-   Las **interfaces `Comunicable` y `Alimentar`**
    

Estas estructuras definen **qué debe hacer un objeto**, pero no necesariamente **cómo lo hará**.


## Herencia

Las clases:

-   `Delfin`
    
-   `Pulpo`
    

**heredan** de `CriaturasMarinas`, obteniendo el atributo `nombre`.

## Polimorfismo

El mismo método puede comportarse de manera diferente dependiendo del objeto.

Ejemplo:
```
nadar()
```

-   El delfín nada moviendo su cola
    
-   El pulpo nada usando sus tentáculos
   
## Sobrescritura de métodos (Override)

Los métodos definidos en la clase abstracta o en las interfaces son **sobrescritos** en las clases que los implementan.

Ejemplo:
````java
@Override
public void comunicarse() {
    System.out.println(nombre+" hace sonidos para comunicarse con sus hermanos");
}
````
## Diferencias entre Interface y Clase Abstracta

| Característica | Interface | Clase Abstracta |
|---|---|---|
| Puede tener constructor | ❌ No | ✅ Sí |
| Puede tener atributos | Solo constantes (`public static final`) | ✅ Sí puede tener atributos normales |
| Herencia múltiple | ✅ Una clase puede implementar varias interfaces | ❌ Una clase solo puede extender una clase abstracta |
| Métodos | Generalmente abstractos (sin implementación) | Puede tener métodos abstractos y métodos con implementación |
| Palabra clave para usarla | `implements` | `extends` |
| Objetivo principal | Definir comportamientos que una clase debe cumplir | Servir como base común para otras clases |
-----
### Ejemplo en el proyecto

Clase abstracta:
````
CriaturasMarinas
````
Define **qué es una criatura marina**.

Interfaces:
````
Comunicable  
Alimentar
````
Definen **acciones que una criatura puede realizar**.

# ¿Por qué se usan las Interfaces? 🚀

Las interfaces se utilizan para:

-   **Separar comportamiento de implementación**
    
-   **Permitir herencia múltiple de comportamiento**
    
-   **Hacer el código más flexible**
    
-   **Facilitar el polimorfismo**
    
-   **Mejorar la arquitectura del software**
    

En este ejemplo permiten que **diferentes criaturas marinas compartan comportamientos**, pero cada una los implemente de forma distinta.

# Conclusión

Este ejemplo muestra cómo combinar **interfaces** y **clases abstractas** para diseñar sistemas orientados a objetos más flexibles.

La clase abstracta define **la estructura base de una criatura marina**, mientras que las interfaces definen **comportamientos específicos que las criaturas pueden realizar**.

Gracias a esto, es posible agregar nuevas criaturas marinas en el futuro reutilizando las mismas interfaces y manteniendo el código organizado, escalable y fácil de mantener.