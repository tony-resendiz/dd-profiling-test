FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY ProfilingTestApp.java .
RUN javac ProfilingTestApp.java

FROM eclipse-temurin:17-jre

ADD https://dtdg.co/latest-java-tracer /opt/datadog/dd-java-agent.jar

ENV DD_SERVICE=dd-profiling-test
ENV DD_ENV=dev
ENV DD_VERSION=0.1.0
ENV DD_PROFILING_ENABLED=true
ENV DD_LOGS_INJECTION=true

WORKDIR /app
COPY --from=build /app/ProfilingTestApp.class .

#ENTRYPOINT ["java", "-javaagent:/opt/datadog/dd-java-agent.jar", "-Ddd.agent.host=datadog-agent", "-Ddd.agent.port=8126", "-Ddd.profiling.enabled=true", "-cp", ".", "ProfilingTestApp"]
ENTRYPOINT ["java", "-javaagent:/opt/datadog/dd-java-agent.jar", "-Ddd.agent.host=datadog-agent", "-Ddd.agent.port=8126", "-cp", ".", "ProfilingTestApp"]