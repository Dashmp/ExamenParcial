#Autor: Dilan Salazar
#Fecha: 06/12/2025
#Descripción: Este archivo se encarga de la creación de un entrono java con servidor WildFly para
#Desplegarlo de forma automática al correr el programa
# Usar la imagen base de OpenJDK
FROM openjdk:25-jdk-slim

# Instala el servidor WildFly
# - Actualiza el sistema (apt-get update)
# - Instala herramientas para descargar y descomprimir (wget, unzip)
# - Descarga el servidor WildFly 26.1.1 desde la web oficial
# - Lo descomprime y lo mueve a la carpeta /opt/wildfly
RUN apt-get update && apt-get install -y wget unzip && \
    wget https://download.jboss.org/wildfly/26.1.1.Final/wildfly-26.1.1.Final.tar.gz && \
    tar -xvzf wildfly-26.1.1.Final.tar.gz && \
    mv wildfly-26.1.1.Final /opt/wildfly

# Establecer variables de entorno para WildFly
ENV WILDFLY_HOME /opt/wildfly
ENV PATH $WILDFLY_HOME/bin:$PATH

# Toma el archivo compilado del pryecto
# y lo copia dentro de la carpeta de despliegues automáticos de WildFly.
# Esto hace que la API arranque automáticamente con el servidor.
COPY target/mi-aplicacion.war $WILDFLY_HOME/standalone/deployments/

# Exponer puertos
# 8080: Para tu aplicación web/API
# 9990: Para la consola de administración de WildFly
EXPOSE 8080 9990

# Comando para iniciar el servidor WildFly
CMD ["standalone.sh", "-b", "0.0.0.0"]
