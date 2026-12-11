---
description: Orquesta el flujo agéntico completo para construir el caso de uso del patrón Facade (análisis, código, pruebas, documentación y revisión).
argument-hint: [temática]   ej.: rpg
---

# Orquestador del flujo agéntico · Patrón Facade

Construye (o reconstruye) el caso de uso del patrón **Facade**
con la temática **$ARGUMENTS** (si no se indica, usa «videojuego de rol (RPG)»)
siguiendo este flujo. Usa la herramienta Agent para delegar en cada subagente
de `.claude/agents/` y **no avances al paso siguiente hasta que el actual esté
aprobado**.

## Paso 1 · Análisis 🔍
Invoca a **analista-de-patrones** con el patrón Facade y la temática.
La especificación debe listar los subsistemas (audio, video, luces…), sus precondiciones y el **orden** de la operación de alto nivel.
Resultado esperado: `docs/flujo_agentico/especificaciones/facade.md`.

## Paso 2 · Desarrollo 👨‍💻
Invoca a **desarrollador-java** con la ruta de la especificación.
Resultado esperado: código en `codigo-fuente/src/rpg/patrones/fachada/`, compilado sin avisos.
La fachada solo coordina y delega; los subsistemas no se conocen entre sí.

## Paso 3 · Pruebas 🧪
Invoca a **probador-java**. Las pruebas deben comprobar el orden exacto de las acciones, el resultado y que el orden equivocado falla sin fachada.
- Si el informe es ❌ **FALLOS** → vuelve al Paso 2 pasando el informe al
  desarrollador. Máximo **3 vueltas**; si siguen los fallos, detente e informa
  al usuario.

## Paso 4 · Documentación 📝
Invoca a **documentador-tecnico**: diagramas UML (solo SVG), infografía (con íconos e
ilustraciones), documento `.md`, PNG y README (que debe explicar qué complejidad oculta la fachada y por qué no elimina la complejidad interna ni debe concentrar todas las responsabilidades).

## Paso 5 · Revisión ✅
Invoca a **revisor-de-calidad**.
- Si responde ❌ **CAMBIOS NECESARIOS** → envía cada cambio al agente
  responsable indicado y repite la revisión (máximo 2 vueltas).

## Cierre
Muestra al usuario:
1. Tabla de archivos creados por tipo (código, pruebas, diagramas, docs).
2. Resultado de las pruebas (superadas / fallidas).
3. Registra la ejecución en `docs/flujo_agentico/bitacora.md` (fecha, vueltas de
   corrección y resultado).
