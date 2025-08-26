# Mi Portafolio (JSP + Bootstrap + Git)

Este repositorio contiene un proyecto base de **portafolio personal** con **HTML5, CSS, Bootstrap y JSP**.
Incluye un **Servlet** para proyectos, un formulario de contacto con validación HTML5 y
una estructura lista para compilar con **Maven** y desplegar en **Tomcat 9**.

---

## Requisitos previos
- Java 11 (o 8+)
- Maven 3.8+
- Apache Tomcat 9.x (usa javax.servlet). Para Tomcat 10 usa jakarta y cambia dependencias/paquetes.
- Git instalado
- Cuenta en GitHub

---

## Ejecutar localmente (rápido)
```bash
# 1) Compilar
mvn clean package

# 2) El .war queda en target/mi-portafolio-1.0-SNAPSHOT.war
#    Despliega en Tomcat copiando el .war a webapps/ o usando tu IDE.
```

---

## Paso a paso de Git (como si fuera la primera vez)

### 1) Configura tu identidad
```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu-correo@example.com"
```

### 2) Inicializa Git en el proyecto
Desde la carpeta del proyecto:
```bash
git init
git branch -M main           # asegura que la rama se llame main
git add .
git commit -m "feat: proyecto base JSP + Bootstrap"
```

### 3) Crea un repositorio en GitHub
- Entra a GitHub → New → Repository → (sin README si ya hiciste commit local).
- Copia la URL **HTTPS** del repo, por ejemplo: `https://github.com/tu-usuario/mi-portafolio.git`

### 4) Conecta y empuja al remoto
```bash
git remote add origin https://github.com/tu-usuario/mi-portafolio.git
git push -u origin main
```

### 5) Flujo de trabajo diario
```bash
git pull                      # trae cambios del remoto
git checkout -b feature/ui    # crea y cambia a una rama de trabajo
# ... haces cambios ...
git add .
git commit -m "feat: navbar responsiva"
git push -u origin feature/ui
```
Luego abres un **Pull Request** en GitHub desde `feature/ui` hacia `main` para revisión.

### 6) Actualizar tu rama con main (opciones)
- Con merge:
  ```bash
  git checkout feature/ui
  git fetch origin
  git merge origin/main
  ```
- Con rebase (historial más lineal):
  ```bash
  git checkout feature/ui
  git fetch origin
  git rebase origin/main
  ```

---

## Estructura del proyecto
```text
src/
  main/
    java/
      com/marco/portfolio/model/Proyecto.java
      com/marco/portfolio/web/ProyectosServlet.java
      com/marco/portfolio/web/ContactoServlet.java
    webapp/
      css/style.css
      includes/navbar.jspf
      includes/footer.jspf
      index.jsp
      proyectos.jsp
      habilidades.jsp
      experiencia.jsp
      contacto.jsp
      WEB-INF/web.xml
pom.xml
.gitignore
README.md
```

---

## Problemas comunes y soluciones
- `fatal: not a git repository`: Asegúrate de estar dentro de la carpeta del proyecto y corre `git init`.
- `Authentication failed`: Revisa usuario/contraseña si usas HTTPS o configura un **Personal Access Token** en GitHub.
- `non-fast-forward`: Primero `git pull --rebase origin main` y luego `git push`.
- Tomcat 10 (jakarta) vs Tomcat 9 (javax): Este proyecto está configurado para **Tomcat 9** (javax). Para Tomcat 10 cambia a dependencias `jakarta.*` y renombra paquetes.