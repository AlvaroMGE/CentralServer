ServidorCentral - Dependencias y configuración

Resumen
-------
Este proyecto requiere varias bibliotecas para soportar:
- JAX-WS (javax.jws.*, javax.xml.ws.Endpoint) para Web Services
- JPA (javax.persistence.*) con Hibernate como implementación
- JavaMail (javax.mail) para notificaciones
- Driver JDBC de PostgreSQL

Lo que agregué
--------------
He creado un `pom.xml` (Maven) en el proyecto con las siguientes dependencias (coordenadas):

- JAX-WS (JAX-WS RI)
  - com.sun.xml.ws:jaxws-rt:2.3.3
- JPA API
  - javax.persistence:javax.persistence-api:2.2
- Hibernate (JPA impl)
  - org.hibernate:hibernate-core:5.6.15.Final
- JavaMail
  - com.sun.mail:javax.mail:1.6.2
- PostgreSQL JDBC
  - org.postgresql:postgresql:42.6.0
- (dev) SLF4J simple logger
  - org.slf4j:slf4j-simple:1.7.36

Instrucciones de build (Windows)
-------------------------------
Opción A — usando Maven (recomendado)
1. Instale Maven en Windows (https://maven.apache.org/install.html) o use el Maven integrado de su IDE.
2. Abra un "Command Prompt" (cmd.exe).
3. Ejecute, desde la carpeta `ServidorCentral`:

   mvn clean package -DskipTests

Si Maven no está en PATH, agregue su carpeta `bin` de Maven al PATH o use su IDE para construir el proyecto.

Opción B — sin Maven
1. Cree una carpeta `lib/` dentro del proyecto.
2. Descargue manualmente los JARs listados arriba y colóquelos en `lib/`.
3. Asegúrese de compilar e iniciar la aplicación usando el classpath que incluya `lib/*`.

Nota sobre `module-info.java`
----------------------------
El proyecto actualmente contiene `src/module-info.java`. Java 9+ introduce módulos, pero la mayoría de artefactos externos (como las dependencias listadas) no proveen módulos automáticos fiables. Opciones:

- Opción 1 (recomendada para simplicidad): eliminar o renombrar `module-info.java` para compilar en el classpath (sin módulos). Esto evita complicaciones con módulos y el classpath funcionará con Maven sin cambios.
- Opción 2: mantener `module-info.java` y declarar `requires` para cada módulo. Esto puede requerir "automatic modules" y ajustes (y es más complejo). Si desea esto, puedo ayudar a generar un `module-info.java` compatible.

Ejemplo mínimo de `module-info.java` (solo si controla todos los módulos):

// module ServidorCentral {
//     requires java.sql; // para JDBC
//     // otras requires según necesidad...
// }

Notas operativas y próximos pasos
--------------------------------
- Si quiere que cree un `Module-Info` compatible, dígame si prefiere trabajar en modular (Java Platform Module System) o en classpath.
- Si desea que incluya una clase de ejemplo para publicar un `Endpoint` JAX-WS o una configuración `persistence.xml` para Hibernate/Postgres, lo puedo agregar.

Estado actual y comprobaciones realizadas
----------------------------------------
- Se creó `pom.xml` con las dependencias solicitadas. (Hecho)
- Intenté ejecutar Maven en este entorno y no está disponible (el comando `mvn` no está instalado en el host). Le expliqué cómo instalarlo y ejecutar el build localmente.

Contacto
-------
Si prefiere, puedo:
- Eliminar temporalmente `module-info.java` para permitir compilación por classpath.
- Añadir ejemplos mínimos: un `Endpoint` JAX-WS de ejemplo y una clase `Main` que publica el servicio.
- Añadir `persistence.xml` y ejemplo de EntityManagerFactory para Hibernate + Postgres.

Indique cuál de las opciones prefiere y continúo implementando los ejemplos.
