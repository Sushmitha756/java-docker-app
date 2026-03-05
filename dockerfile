FROM king019/jdk:latest
WORKDIR /app
COPY app.java .
RUN javac app.java
CMD ["java","app"]