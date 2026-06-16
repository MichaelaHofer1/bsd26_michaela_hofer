# Exercise 2

1. Versions of Maven, Java, Javac:
![versions](./resources/images/versions.png)
2. created a new branch "init_project"
3. created a new maven project
4. added Calculator.java and Main.java file, run it
5. new directory target appeared:
![target-directory](./resources/images/ex2_1.png)
6. added build-block to pom.xml, built maven project
![build success](./resources/images/ex2_2.png)
7. run project via "mvn exec:java"
![mvn exec:java](./resources/images/ex2_3.png)
8. added log4j2.xml dependency, created Logger-Object and added logger.info and logger.error 
-> saw nothing in the console, because log.error was in try-catch block 
![log.error](./resources/images/ex2_4.png)
9. created log4j2.xml file and logs directory
10. added configuration for log4j2.xml file
![logfile](./resources/images/ex2_5.png)
