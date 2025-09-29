<div align="center">
    <h1>⚔️ JoJo's Bizarre Adventure: Character & Stand Guide 🗿</h1>
    <p>
        Una aplicación nativa para Android desarrollada en <strong>Kotlin</strong>. Este proyecto cumple con los requisitos académicos de demostrar una jerarquía de navegación de tres niveles con transiciones inmersivas y diseño temático.
    </p>
</div>

<hr>

<h2 id="android-nativo-kotlin" align="center">🌟 La Aventura Comienza: Android Nativo (Kotlin)</h2>

<p>
    Esta aplicación te guía a través de los protagonistas de JoJo's Bizarre Adventure, utilizando una arquitectura moderna basada en <strong>Activities</strong> y <strong>Fragments</strong> para una experiencia modular y fluida.
</p>

<h3>Características Principales</h3>
<ul>
    <li>
        <strong>Jerarquía de 3 Niveles:</strong> La navegación está estructurada jerárquicamente:
        <ol>
            <li><strong>Nivel 1 (MainActivity):</strong> Lista de Protagonistas.</li>
            <li><strong>Nivel 2 (DetallePersonajeActivity):</strong> Biografía y Galería.</li>
            <li><strong>Nivel 3 (DetalleStandActivity):</strong> Estadísticas y Habilidades del Stand.</li>
        </ol>
    </li>
    <li>
        <strong>Transiciones Creativas:</strong>
        <ul>
            <li><strong>Efecto de Zoom/Escala:</strong> Los elementos del carrusel en el Nivel 1 se agrandan al pasar por el centro (Listas Horizontales Inmersivas).</li>
            <li><strong>Transición de Elemento Compartido (Shared Element Transition):</strong> Animación fluida al ampliar una foto desde la galería.</li>
        </ul>
    </li>
    <li>
        <strong>Diseño Temático:</strong> Uso de fuentes personalizadas (acordes a la temática), fondos únicos por personaje y Stand, y justificación de texto con HTML.
    </li>
    <li><strong>Puntos de Interés:</strong> La galería de fotos (Nivel 2) y la imagen del Stand (Nivel 2) son elementos interactivos clave que inician la navegación profunda.</li>
</ul>

<h3>📸 Capturas de Pantalla y Navegación</h3>
<table align="center">
    <tr>
        <td align="center">
            <strong>Nivel 1: Lista de Protagonistas</strong><br>
            <img src="https://github.com/user-attachments/assets/3bdec21a-7f7b-4025-95d0-2dcf96f5afd0" width="200"><br>
            <em>Carrusel horizontal con efecto de zoom. Cada elemento inicia el viaje al Nivel 2.</em>
        </td>
        <td align="center">
            <strong>Nivel 2: Detalles del Personaje</strong><br>
            <img src="https://github.com/user-attachments/assets/c8a54c8d-2ac8-450e-a0e1-25193634e071" width="200"><br>
            <em>Muestra la biografía, y la Galería de fotos interactiva.</em>
        </td>
        <td align="center">
            <strong>Transición Compartida (Galería)</strong><br>
            <img src="https://github.com/user-attachments/assets/506d9138-97f1-4e82-a675-49311b9f1585" width="200">
            <img src="https://github.com/user-attachments/assets/862d3f94-a70b-4a70-bc1f-0756a9a67765" width="200"><br>
            <em>Al hacer clic en una foto, esta se agranda con una animación profesional.</em>
        </td>
    </tr>
    <tr>
        <td align="center" colspan="3">
            <strong>Nivel 3: Detalles del Stand</strong><br>
            <img src="https://github.com/user-attachments/assets/824e23ff-190b-4c4d-a0de-c508efad6b92" width="200">
            <img src="https://github.com/user-attachments/assets/028c8ccb-c5d2-493e-a13c-12118cb290ac" width="200"><br>
            <em>Muestra el nombre, imagen, descripción de habilidades.</em>
        </td>
    </tr>
</table>

<h3>🛠️ Tecnologías Utilizadas</h3>
<ul>
    <li><strong>Lenguaje:</strong> Kotlin</li>
    <li><strong>Arquitectura:</strong> Single-Activity, Múltiples Fragments (Modularidad).</li>
    <li><strong>Librerías Principales:</strong>
        <ul>
            <li><strong>AndroidX Core:</strong> Soporte moderno y manejo de compatibilidad de API.</li>
            <li><strong>View Binding:</strong> Acceso seguro y limpio a las vistas.</li>
            <li><strong>Parcelable/Parcelize:</strong> Paso de objetos complejos (Personaje, Stand) entre componentes.</li>
            <li><strong>RoundedImageView:</strong> Para bordes curvos en las imágenes del carrusel.</li>
            <li><strong>MPAndroidChart:</strong> Para gráficas de radar de estadísticas.</li>
        </ul>
    </li>
    <li><strong>IDE:</strong> Android Studio</li>
</ul>

<h3>🚀 Instalación y Ejecución</h3>
<ol>
    <li>Clona el repositorio usando Git Bash:
        <code>git clone https://github.com/leay21/Tarea2</code></li>
    <li>Abre Android Studio y selecciona <strong>"Open an existing Project"</strong> navegando a la carpeta del proyecto.</li>
    <li>Espera a que Gradle sincronice todas las dependencias. Si hay errores, haz clic en <strong>Sync Now</strong>.</li>
    <li>Selecciona un emulador o un dispositivo físico (API 26 o superior recomendado) y presiona el botón "Run".</li>
</ol>

<hr>

<h2 id="autor" align="center">👦🏻 Autor y Agradecimientos</h2>
<h3>Toral Alvarez Yael Adair</h3>
<h3>Desarrollo de Aplicaciones Móviles Nativas</h3>
<h3>7CV2</h3>
<p align="center">
    Gracias por revisar este proyecto.
</p>
