Ingeniería directa: PlantUML a Java

Para realizar la ingeniería directa se utilizó el script "herramientas/plantuml_to_java.py" sobre "diagrama_clases.puml".

Comando ejecutado desde la carpeta del proyecto:

```bash
python herramientas/plantuml_to_java.py diagrama_clases.puml codigo_generado_automaticamente
```

El script genera una primera estructura Java a partir de las clases, atributos, métodos, visibilidad y herencia descritos en PlantUML. Los archivos resultantes se guardan en "codigo_generado_automaticamente/".

El código generado automáticamente es un esqueleto inicial: contiene comentarios y valores de retorno provisionales. Después se completó y adaptó manualmente la implementación funcional que está en "src/devstudio/", añadiendo la lógica de asignación de proyectos, validaciones, costes, progreso e informes.

Se conserva el script original proporcionado y una copia de trabajo que añade la importación de "ArrayList" cuando el diagrama utiliza ese tipo.
