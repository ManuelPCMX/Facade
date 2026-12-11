# 🧪 Pruebas · Patrón Facade

## Estrategia
- **Pruebas unitarias automáticas** escritas en Java puro.
- Se usa un **mini marco de pruebas propio** ([Verificador.java](../pruebas/src/rpg/pruebas/Verificador.java))
  para no depender de JUnit ni de descargas: el proyecto se prueba solo con el JDK.
- Comparan la **lista exacta y ordenada** de acciones de `iniciarPelicula` y `terminarPelicula`.
- Comprueban el **estado final** de cada subsistema y el resultado devuelto.
- Demuestran que, **sin fachada**, el orden equivocado lanza `IllegalStateException`.
- Usan **reflexión** para verificar que la fachada solo expone dos operaciones y que ningún subsistema depende de otro.
- [EjecutorDePruebas.java](../pruebas/src/rpg/pruebas/EjecutorDePruebas.java) termina con
  código de salida `0` si todo pasa y `1` si algo falla (útil para integración continua).

## Cómo ejecutarlas
```powershell
.\scripts\probar.ps1      # Windows
./scripts/probar.sh       # Linux / macOS / Git Bash
```

## Casos de prueba ([PruebasFachada.java](../pruebas/src/rpg/pruebas/PruebasFachada.java))
| # | Prueba |
|---|---|
| 1 | la fachada ofrece una interfaz simple: dos operaciones públicas |
| 2 | iniciarPelicula coordina 10 acciones en el orden correcto |
| 3 | iniciarPelicula delega en los cuatro subsistemas y deja la sala lista |
| 4 | terminarPelicula apaga en orden inverso y enciende las luces |
| 5 | sin fachada, el orden equivocado falla: reproducir sin cargar |
| 6 | sin fachada, el orden equivocado falla: volumen o entrada con el equipo apagado |
| 7 | cada subsistema conserva una responsabilidad concreta y no conoce a los demás |
| 8 | los subsistemas siguen disponibles para usos avanzados |
| 9 | validaciones: título vacío y subsistema faltante |

## Último resultado
Ejecutado el 11/12/2026 con OpenJDK 26 en Windows 11:
```text
PRUEBAS AUTOMÁTICAS - PATRÓN FACADE

== Facade - FachadaCineEnCasa ==
  [OK]    la fachada ofrece una interfaz simple: dos operaciones públicas
  [OK]    iniciarPelicula coordina 10 acciones en el orden correcto
  [OK]    iniciarPelicula delega en los cuatro subsistemas y deja la sala lista
  [OK]    terminarPelicula apaga en orden inverso y enciende las luces
  [OK]    sin fachada, el orden equivocado falla: reproducir sin cargar
  [OK]    sin fachada, el orden equivocado falla: volumen o entrada con el equipo apagado
  [OK]    cada subsistema conserva una responsabilidad concreta y no conoce a los demás
  [OK]    los subsistemas siguen disponibles para usos avanzados
  [OK]    validaciones: título vacío y subsistema faltante

------------------------------------------------------------
Pruebas superadas: 9
Pruebas fallidas:  0
RESULTADO: TODAS LAS PRUEBAS PASARON
------------------------------------------------------------
```
Además, el código compila con `javac -Xlint:all` **sin ningún aviso**.
