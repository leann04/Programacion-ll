// ==================== CLASE ESTUDIANTE ====================
class Estudiante {
    private final String nombre;
    private final String apellido;
    private final String curso;
    private double calificacion;
    
    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }
    
    public void mostrarInfo() {
        System.out.println("\n=== Información del Estudiante ===");
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
    }
    
    public void subirCalificacion(double puntos) {
        calificacion += puntos;
        System.out.println("Calificación aumentada en " + puntos + " puntos");
    }
    
    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        System.out.println("Calificación disminuida en " + puntos + " puntos");
    }
}

// ==================== CLASE MASCOTA ====================
class Mascota {
    private final String nombre;
    private final String especie;
    private int edad;
    
    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }
    
    public void mostrarInfo() {
        System.out.println("\n=== Información de la Mascota ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " años");
    }
    
    public void cumplirAnios() {
        edad++;
        System.out.println(nombre + " cumplió años! Ahora tiene " + edad + " años");
    }
}

// ==================== CLASE LIBRO ====================
class Libro {
    private final String titulo;
    private final String autor;
    private int anioPublicacion;
    
    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    
    // Setter con validación
    public void setAnioPublicacion(int anio) {
        if (anio > 0 && anio <= 2025) {
            this.anioPublicacion = anio;
            System.out.println("Año de publicación actualizado correctamente a: " + anio);
        } else {
            System.out.println("Error: Año inválido. Debe ser entre 1 y 2025");
        }
    }
    
    public void mostrarInfo() {
        System.out.println("\n=== Información del Libro ===");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de Publicación: " + anioPublicacion);
    }
}

// ==================== CLASE GALLINA ====================
class Gallina {
    private final int idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("Gallina #" + idGallina + " puso un huevo!");
    }
    
    public void envejecer() {
        edad++;
        System.out.println("Gallina #" + idGallina + " envejeció. Ahora tiene " + edad + " años");
    }
    
    public void mostrarEstado() {
        System.out.println("\n=== Estado de Gallina #" + idGallina + " ===");
        System.out.println("Edad: " + edad + " años");
        System.out.println("Huevos puestos: " + huevosPuestos);
    }
}

// ==================== CLASE NAVE ESPACIAL ====================
class NaveEspacial {
    private final String nombre;
    private double combustible;
    private static final double COMBUSTIBLE_MAXIMO = 100.0;
    private static final double CONSUMO_DESPEGUE = 20.0;
    private static final double CONSUMO_POR_KM = 1.0;
    
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = Math.min(combustible, COMBUSTIBLE_MAXIMO);
    }
    
    public void despegar() {
        if (combustible >= CONSUMO_DESPEGUE) {
            combustible -= CONSUMO_DESPEGUE;
            System.out.println(nombre + " ha despegado! (Consumió " + CONSUMO_DESPEGUE + " unidades)");
        } else {
            System.out.println("Error: Combustible insuficiente para despegar");
        }
    }
    
    public void avanzar(double distancia) {
        double combustibleNecesario = distancia * CONSUMO_POR_KM;
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.println(nombre + " avanzó " + distancia + " km (Consumió " + combustibleNecesario + " unidades)");
        } else {
            System.out.println("Error: Combustible insuficiente para avanzar " + distancia + " km");
            System.out.println("Combustible disponible: " + combustible + " unidades");
        }
    }
    
    public void recargarCombustible(double cantidad) {
        double combustibleAntes = combustible;
        combustible = Math.min(combustible + cantidad, COMBUSTIBLE_MAXIMO);
        double recargado = combustible - combustibleAntes;
        System.out.println("Se recargaron " + recargado + " unidades de combustible");
        if (recargado < cantidad) {
            System.out.println("(El tanque está lleno, no se pudo recargar todo)");
        }
    }
    
    public void mostrarEstado() {
        System.out.println("\n=== Estado de " + nombre + " ===");
        System.out.println("Combustible: " + combustible + "/" + COMBUSTIBLE_MAXIMO + " unidades");
    }
}

// ==================== CLASE PRINCIPAL ====================
public class TrabajoPracticoPOO {
    public static void main(String[] args) {
        
        
        // ========== EJERCICIO 1: ESTUDIANTE ==========
        System.out.println("\n\n>>> EJERCICIO 1: REGISTRO DE ESTUDIANTES <<<");
        System.out.println("─────────────────────────────────────────────");
        
        Estudiante estudiante1 = new Estudiante("Juan", "Pérez", "Programación II", 7.5);
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(1.5);
        estudiante1.bajarCalificacion(0.5);
        estudiante1.mostrarInfo();
        
        // ========== EJERCICIO 2: MASCOTA ==========
        System.out.println("\n\n>>> EJERCICIO 2: REGISTRO DE MASCOTAS <<<");
        System.out.println("──────────────────────────────────────────");
        
        Mascota mascota1 = new Mascota("Luna", "Gato", 3);
        mascota1.mostrarInfo();
        System.out.println("\nSimulando el paso del tiempo...");
        mascota1.cumplirAnios();
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
        
        // ========== EJERCICIO 3: LIBRO ==========
        System.out.println("\n\n>>> EJERCICIO 3: ENCAPSULAMIENTO CON LIBRO <<<");
        System.out.println("───────────────────────────────────────────────");
        
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967);
        libro1.mostrarInfo();
        System.out.println("\nIntentando modificar con año inválido:");
        libro1.setAnioPublicacion(3000);
        System.out.println("\nIntentando modificar con año válido:");
        libro1.setAnioPublicacion(1985);
        libro1.mostrarInfo();
        
        // ========== EJERCICIO 4: GALLINAS ==========
        System.out.println("\n\n>>> EJERCICIO 4: GESTIÓN DE GALLINAS <<<");
        System.out.println("─────────────────────────────────────────");
        
        Gallina gallina1 = new Gallina(1, 2);
        Gallina gallina2 = new Gallina(2, 1);
        
        System.out.println("\nSimulando acciones de las gallinas...");
        gallina1.ponerHuevo();
        gallina1.ponerHuevo();
        gallina1.envejecer();
        
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();
        gallina2.envejecer();
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        // ========== EJERCICIO 5: NAVE ESPACIAL ==========
        System.out.println("\n\n>>> EJERCICIO 5: SIMULACIÓN DE NAVE ESPACIAL <<<");
        System.out.println("─────────────────────────────────────────────────");
        
        NaveEspacial nave = new NaveEspacial("Apollo X", 50);
        nave.mostrarEstado();
        
        System.out.println("\nIntentando avanzar sin suficiente combustible:");
        nave.avanzar(40);
        
        System.out.println("\nRecargando combustible:");
        nave.recargarCombustible(30);
        
        System.out.println("\nDespegando:");
        nave.despegar();
        
        System.out.println("\nAvanzando correctamente:");
        nave.avanzar(40);
        
        nave.mostrarEstado();
        
       
    }
}
