FROM tomcat:9.0-jdk11

LABEL maintainer="campus-market"

# 删除默认 ROOT 应用（可选）
RUN rm -rf /usr/local/tomcat/webapps/ROOT

COPY target/campus-market.war /usr/local/tomcat/webapps/campus-market.war

ENV DB_HOST=db \
    DB_PORT=3306 \
    DB_NAME=campus_market \
    DB_USERNAME=root \
    DB_PASSWORD=123456 \
    JAVA_OPTS="-Dfile.encoding=UTF-8"

EXPOSE 8080

CMD ["catalina.sh", "run"]
