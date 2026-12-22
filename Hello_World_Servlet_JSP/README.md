# Hello World using Servlet and JSP

A beginner-friendly Maven WAR project for **Apache Tomcat 10.1.x** and **JDK 21**.
It uses Jakarta Servlet 6.0 and JSP/JSTL. The servlet receives a browser request,
reads an optional `name` parameter, places a greeting in the request, and forwards
to a JSP page to display it.

## 1. Prerequisites

- JDK 21 installed
- Apache Maven installed and available as `mvn`
- Apache Tomcat 10.1.x installed
- Internet access for Maven to download dependencies on the first build

Check installations in CMD:

```cmd
java -version
mvn -version
```

## 2. Open the project

1. Extract `Hello_World_Servlet_JSP_Student_Project.zip`.
2. Open the extracted `Hello_World_Servlet_JSP` folder in VS Code or another IDE.
3. Open a terminal in the folder containing `pom.xml`.

## 3. Build the project

Run:

```cmd
mvn clean package
```

When the build succeeds, Maven creates:

```text
target\hello-world-servlet-jsp.war
```

## 4. Deploy to Tomcat

**Yes, the WAR file must be deployed to Tomcat. Do not copy the whole source ZIP or project folder into Tomcat.**

For the Tomcat installation at `C:\apache-tomcat-10.1.62`:

1. Copy `target\hello-world-servlet-jsp.war`.
2. Paste it into `C:\apache-tomcat-10.1.62\webapps`.
3. Start Tomcat using `C:\apache-tomcat-10.1.62\bin\startup.bat`.
4. Tomcat automatically expands and deploys the WAR.

If Tomcat is already running with an older version of this same app, stop Tomcat first, replace the old WAR and its expanded `hello-world-servlet-jsp` folder in `webapps`, then start Tomcat again.

## 5. Open the application

Open this URL in a browser:

```text
http://localhost:8080/hello-world-servlet-jsp/
```

Click **Open Hello Servlet** or go directly to:

```text
http://localhost:8080/hello-world-servlet-jsp/hello
```

To pass a name:

```text
http://localhost:8080/hello-world-servlet-jsp/hello?name=Lokesh
```

Expected greeting:

```text
Hello, Lokesh!
```

If no name is provided, the page displays `Hello, Student!`.

## 6. Understand the request flow

```text
Browser
  |
  | GET /hello?name=Lokesh
  v
HelloServlet.java
  |
  | request.getParameter("name")
  | request.setAttribute("message", ...)
  | forward(...)
  v
/WEB-INF/views/hello.jsp
  |
  | JSTL c:out displays the message
  v
Browser displays: Hello, Lokesh!
```

## 7. Important files

- `pom.xml` — Maven project configuration and dependencies.
- `HelloServlet.java` — receives the HTTP GET request and prepares the greeting.
- `index.jsp` — simple home page with a link to the servlet.
- `hello.jsp` — displays the greeting prepared by the servlet.

The JSP view is inside `WEB-INF` so users cannot open it directly by URL. The servlet forwards to it.

## 8. Common issues

- **404:** Confirm Tomcat is running, the WAR is inside `webapps`, and the URL uses the exact WAR context name.
- **Port 8080 already in use:** Another process or Tomcat instance may already be using the port.
- **`mvn` is not recognized:** Maven is not installed or its `bin` directory is not in PATH.
- **Java version issue:** Check `java -version` and `mvn -version`. The project compiles to Java 17 bytecode and can be built with JDK 21.
- **Changes not visible:** Rebuild with `mvn clean package` and redeploy the new WAR.

## 9. Classroom exercises

1. Change the default greeting from `Student` to your own default.
2. Pass a different name through the URL.
3. Change the JSP heading and paragraph.
4. Add another request parameter such as `course`.
5. Create a second servlet mapped to `/welcome`.

---
Prepared as a starter practical for The Tech Forge Academy.
