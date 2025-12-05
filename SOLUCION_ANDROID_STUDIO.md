# 🔧 Solución: Proyecto no se visualiza en Android Studio

## ✅ Problema Resuelto

He corregido el conflicto de Google Services que estaba causando el error de compilación.

---

## 📋 Pasos para Visualizar el Proyecto Correctamente

### **1. Invalidar Caché de Android Studio**

1. Abre Android Studio
2. Ve a **File** → **Invalidate Caches / Restart...**
3. Selecciona **"Invalidate and Restart"**
4. Espera a que Android Studio se reinicie

### **2. Sincronizar Gradle**

Una vez reiniciado Android Studio:

1. Haz clic en **File** → **Sync Project with Gradle Files**
   - O presiona el botón de elefante 🐘 en la barra superior
2. Espera a que termine la sincronización (puede tardar 1-3 minutos)

### **3. Limpiar y Reconstruir el Proyecto**

```
1. Build → Clean Project
2. Esperar a que termine
3. Build → Rebuild Project
```

### **4. Si Aún No Funciona - Borrar Caché Manualmente**

Cierra Android Studio y ejecuta estos comandos:

**En Windows (CMD o PowerShell):**
```bash
cd C:\Users\lopez\AndroidStudioProjects\cluade
rmdir /s /q .gradle
rmdir /s /q .idea
rmdir /s /q app\build
```

Luego:
1. Reabre el proyecto en Android Studio
2. Gradle se sincronizará automáticamente
3. Espera a que termine la sincronización

---

## 🐛 Errores Corregidos

### ✅ Error 1: Conflicto de Google Services
```
❌ Antes:
buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.4.0")
    }
}

✅ Ahora: Eliminado (no se usa Firebase)
```

### ✅ Error 2: Plugin duplicado
```
❌ Antes: id("com.google.gms.google-services") en app/build.gradle.kts
✅ Ahora: Eliminado
```

---

## 📂 Verificar Estructura del Proyecto

Después de la sincronización, deberías ver esta estructura en Android Studio:

```
📁 cluade
├── 📁 app
│   ├── 📁 src
│   │   ├── 📁 main
│   │   │   ├── 📁 java/com/example/cluade
│   │   │   │   ├── 📁 data
│   │   │   │   │   ├── 📁 database (8 entities, 8 DAOs)
│   │   │   │   │   ├── 📁 model
│   │   │   │   │   ├── 📁 repository (8 repositories)
│   │   │   │   │   └── SessionManager.kt
│   │   │   │   ├── 📁 ui
│   │   │   │   │   ├── 📁 navigation
│   │   │   │   │   ├── 📁 screens (14 screens)
│   │   │   │   │   ├── 📁 theme
│   │   │   │   │   └── 📁 viewmodel
│   │   │   │   ├── 📁 notification
│   │   │   │   ├── 📁 worker
│   │   │   │   ├── 📁 util
│   │   │   │   └── MainActivity.kt
│   │   │   ├── 📁 res
│   │   │   └── AndroidManifest.xml
│   │   └── 📁 test
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 🎨 Vista del Proyecto en Android Studio

### **Project View (Izquierda):**
- Si no ves los archivos, cambia de **"Android"** a **"Project"** en el dropdown superior

### **Build Output (Abajo):**
- Verifica que no haya errores rojos
- Los warnings amarillos son normales

---

## ⚠️ Errores Comunes y Soluciones

### **Error: "SDK location not found"**
```
Solución:
1. File → Project Structure → SDK Location
2. Verifica que Android SDK esté configurado
3. Si no está, descárgalo desde SDK Manager
```

### **Error: "Gradle sync failed"**
```
Solución:
1. File → Settings → Build → Gradle
2. Cambia "Gradle JDK" a una versión 17 o superior
3. Click OK y vuelve a sincronizar
```

### **Error: "Cannot resolve symbol"**
```
Solución:
1. Build → Clean Project
2. Build → Rebuild Project
3. File → Sync Project with Gradle Files
```

### **Error: "Plugin not found"**
```
Solución:
1. Verifica tu conexión a internet
2. File → Settings → Appearance & Behavior → System Settings → HTTP Proxy
3. Asegúrate que esté en "No proxy" o configura tu proxy
```

---

## 🚀 Ejecutar el Proyecto

Una vez sincronizado correctamente:

### **En Emulador:**
1. Crea un AVD (Android Virtual Device):
   - Tools → Device Manager → Create Device
   - Selecciona: Pixel 5 o similar
   - Sistema: Android 13 (API 33) o superior
   - Finish

2. Ejecuta:
   - Click en el botón ▶️ verde (Run 'app')
   - O presiona `Shift + F10`

### **En Dispositivo Físico:**
1. Activa "Opciones de Desarrollador" en tu dispositivo
2. Activa "Depuración USB"
3. Conecta el dispositivo por USB
4. Click en ▶️ Run y selecciona tu dispositivo

---

## 📊 Verificar que Todo Funciona

Después de ejecutar, deberías ver:

1. ✅ **LoginScreen** (pantalla de inicio de sesión)
2. ✅ Puedes registrarte con:
   - Nombre: Test User
   - Email: test@test.com
   - Contraseña: test123

3. ✅ Una vez dentro verás:
   - Dashboard con estados de ánimo
   - Sección "Apoyo Profesional" con:
     - 👨‍⚕️ Directorio de Psicólogos
     - 📝 Reporte Anónimo

4. ✅ Bottom Navigation con 5 tabs:
   - Inicio
   - Test
   - Comunidad
   - Chat
   - Ajustes

---

## 💡 Tips Adicionales

### **Mejorar Rendimiento de Gradle:**
Edita `gradle.properties` y agrega:
```properties
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=512m
org.gradle.parallel=true
org.gradle.caching=true
```

### **Habilitar Auto-Import:**
```
File → Settings → Editor → General → Auto Import
☑️ Optimize imports on the fly
☑️ Add unambiguous imports on the fly
```

### **Ver Logs en Tiempo Real:**
```
View → Tool Windows → Logcat
Filtra por: "com.example.cluade"
```

---

## 📞 Si Nada Funciona

Reinstala el proyecto desde cero:

1. Cierra Android Studio
2. Borra la carpeta `.gradle` y `.idea`
3. Abre Android Studio
4. File → Open → Selecciona la carpeta del proyecto
5. Espera a que Gradle sincronice automáticamente

---

## ✅ Checklist Final

- [ ] Android Studio versión 2023.1 o superior
- [ ] JDK 17 o superior instalado
- [ ] Android SDK instalado (API 24 - API 36)
- [ ] Caché invalidado
- [ ] Gradle sincronizado sin errores
- [ ] Proyecto compilado exitosamente
- [ ] Puedes ver todos los archivos en Project View

---

**¡Proyecto listo para usar! 🎉**

Si después de seguir todos estos pasos aún tienes problemas, es posible que sea un issue con tu instalación de Android Studio. Considera reinstalar Android Studio.
