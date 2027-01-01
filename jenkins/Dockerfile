FROM jenkins/jenkins
USER root
COPY --from=eclipse-temurin:17-jdk /opt/java/openjdk /usr/lib/jvm/temurin-17
COPY --from=docker:cli /usr/local/bin/docker /usr/local/bin/docker
COPY --from=docker:cli /usr/local/libexec/docker/cli-plugins /usr/local/libexec/docker/cli-plugins
USER jenkins

