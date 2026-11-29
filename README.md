# DS.3E1--Ejercicio-5-Generador-de-Personajes-para-Videojuego-de-Rol

**Explicación y Razonamiento de la Solución:**

&gt; **Razonamiento:** Para eliminar los bloques condicionales gigantescos (`if/switch`) en la selección de héroes y delegar la configuración inicial de estadísticas (vida, ataque, defensa) y armas, se utiliza **Factory Method**:

* **Abstracción del Producto (** **Personaje** **):** Establece los atributos de combate básicos y las acciones comunes de todos los héroes.
* **Productos Concretos (** **Guerrero** **,** **Mago** **,** **Arquero** **):** Inicializan sus atributos de combate predeterminados según su rol.
* **Creador Abstracto (** **CreadorPersonaje** **):** Declara el método de fábrica `crearPersonaje()` junto con la rutina que asigna automáticamente el arma inicial del héroe al construirlo.
* **Creadores Concretos (** **CreadorGuerrero** **,** **CreadorMago** **,** **CreadorArquero** **):** Encapsulan la instanciación de cada clase y la asignación del equipo inicial característico.

* <img width="1280" height="226" alt="captura" src="https://github.com/user-attachments/assets/d95b3d1e-fea6-438b-b66a-f3ff7f8bc883" />
