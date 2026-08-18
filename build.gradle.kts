plugins {
    java
    war
}

group = "com.crimsonlogic"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {

    // ============================================
    // SPRING MVC
    // ============================================

    implementation("org.springframework:spring-webmvc:5.3.39")

    // Spring JDBC - DataSource
    implementation("org.springframework:spring-jdbc:5.3.39")


    // ============================================
    // MYBATIS
    // ============================================

    implementation("org.mybatis:mybatis:3.5.19")

    implementation("org.mybatis:mybatis-spring:2.1.2")


    // ============================================
    // MYSQL
    // ============================================

    implementation("com.mysql:mysql-connector-j:9.4.0")


    // ============================================
    // BCRYPT
    // ============================================

    implementation("at.favre.lib:bcrypt:0.10.2")


    // ============================================
    // SERVLET API
    // Tomcat 9
    // ============================================

    compileOnly("javax.servlet:javax.servlet-api:4.0.1")


    // ============================================
    // JSP
    // ============================================

    compileOnly("javax.servlet.jsp:javax.servlet.jsp-api:2.3.3")


    // ============================================
    // JSTL
    // ============================================

    implementation("javax.servlet:jstl:1.2")


    // ============================================
    // TESTING
    // ============================================

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.test {
    useJUnitPlatform()
}