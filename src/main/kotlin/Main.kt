fun main() {
    println("Ejercicio 1")
    val cuenta = CuentaBancaria()
    cuenta.depositar(100.0)
    println("Deposito: ${cuenta.consultarSaldo()}")
    val retiro = 20.0
    cuenta.retirar(retiro)
    println("Retiro: $retiro")
    println("Saldo actual: ${cuenta.consultarSaldo()}")
    println("___________________________________")
    println("Ejercicio 2")
    val empleado = Empleado("Juan", 5000.0)
    empleado.mostrarInformacion()
    val gerente = Gerente("Pedro", 8000.0, 1000)
    gerente.mostrarInformacion()
    val desarrollador = Desarrollador("Maria", 6000.0, "Kotlin")
    desarrollador.mostrarInformacion()
    println("___________________________________")
    println("Ejercicio 3")
    val calculadora = Calculadora()
    println("Suma de enteros: ${calculadora.sumar(2, 3)}")
    println("Suma de enteros con tercer parametro: ${calculadora.sumar(2, 3, 4)}")
    println("Suma de decimales: ${calculadora.sumar(2.5, 3.5)}")
    println("___________________________________")
    println("Ejercicio 4")
    val cuadrado = Cuadrado(5.0)
    println("Area del cuadrado: ${cuadrado.calcularArea()}")
    val triangulo = Triangulo(4.0, 3.0)
    println("Area del triangulo: ${triangulo.calcularArea()}")
    println("___________________________________")
    println("Ejercicio 5")
    val listaAnimales = mutableListOf<IAnimal>()
    listaAnimales.add(Gato("Garfield"))
    listaAnimales.add(Gato("Titi"))
    listaAnimales.add(Gato("Mindy"))
    listaAnimales.add(Gato("Misty"))
    listaAnimales.add(Perro("Fido"))
    listaAnimales.add(Perro("Max"))
    listaAnimales.add(Perro("Rolo"))
    listaAnimales.add(Perro("Jose"))
    listaAnimales.forEach {
        println("${it.getNombre()} es un ${if (it is Perro) "perro" else "gato"} ")
        it.HacerSonido()
    }
}

/**
 * Clase básica que representa una cuenta bancaria con operaciones de depósito, retiro y consulta de
 * saldo. Ejemplo de encapsulamiento con propiedades privadas y métodos públicos.
 */
class CuentaBancaria {
    private var saldo: Double = 0.0

    public fun depositar(monto: Double) {
        assert(monto > 0)
        saldo += monto
    }
    public fun retirar(monto: Double) {
        assert(monto > 0)
        assert(saldo >= monto)
        saldo -= monto
    }
    public fun consultarSaldo() = saldo
}

/**
 * HERENCIA: Clase base que define la estructura común para todos los empleados. La palabra 'open'
 * permite que esta clase sea heredada por otras clases.
 */
open class Empleado(private val nombre: String, private val salario: Double) {
    /**
     * Método virtual que puede ser sobrescrito por las clases hijas. 'open' permite que el método
     * sea overrideado.
     */
    open fun mostrarInformacion() {
        println("Informacion del empleado: \n Nombre: $nombre\n Salario: $salario")
    }
}

/**
 * HERENCIA: Clase que hereda de Empleado usando ':' Demuestra cómo una clase hija extiende la
 * funcionalidad de la clase padre.
 */
class Gerente(
        private val nombre: String,
        private val salario: Double,
        private val bonificacion: Int
) : Empleado(nombre, salario) {
    /**
     * POLIMORFISMO: Sobrescribe el método de la clase padre con implementación específica.
     * 'override' redefine el comportamiento heredado.
     */
    override fun mostrarInformacion() {
        println(
                "Informacion del gerente: \n Nombre: $nombre\n Salario: $salario\n Bonificacion: $bonificacion"
        )
    }
}

/**
 * HERENCIA: Otra clase hija que hereda de Empleado. Muestra cómo diferentes clases pueden heredar
 * de la misma clase base.
 */
class Desarrollador(
        private val nombre: String,
        private val salario: Double,
        private val lenguaje: String
) : Empleado(nombre, salario) {
    /**
     * POLIMORFISMO: Implementación específica del método heredado. Cada clase hija puede tener su
     * propia versión del método.
     */
    override fun mostrarInformacion() {
        println(
                "Informacion del Desarrollador: \n Nombre: $nombre\n Salario: $salario\n Lenguaje: $lenguaje"
        )
    }
}

/**
 * OVERLOADING: Clase que demuestra sobrecarga de métodos. Un mismo nombre de método con diferentes
 * parámetros (cantidad o tipo).
 */
class Calculadora {
    /** Suma dos enteros */
    fun sumar(a: Int, b: Int): Int {
        return a + b
    }
    /** OVERLOADING: Mismo nombre, diferente cantidad de parámetros */
    fun sumar(a: Int, b: Int, c: Int): Int {
        return a + b + c
    }
    /** OVERLOADING: Mismo nombre, diferente tipo de parámetros */
    fun sumar(a: Double, b: Double): Double {
        return a + b
    }
}

/**
 * HERENCIA CON CLASES ABSTRACTAS: Clase base que no puede ser instanciada directamente. Define un
 * contrato que las clases hijas deben implementar.
 */
abstract class Figura {
    /** Método abstracto que debe ser implementado por todas las clases hijas */
    abstract fun calcularArea(): Double
}

/**
 * HERENCIA: Clase que hereda de la clase abstracta Figura. Debe implementar obligatoriamente todos
 * los métodos abstractos.
 */
class Cuadrado(private val lado: Double) : Figura() {
    /** POLIMORFISMO: Implementación específica del método abstracto. */
    override fun calcularArea(): Double {
        return lado * lado
    }
}

/** HERENCIA: Otra implementación de la clase abstracta Figura. */
class Triangulo(private val base: Double, private val altura: Double) : Figura() {
    /** POLIMORFISMO: Implementación específica para calcular área de triángulo. */
    override fun calcularArea(): Double {
        return (base * altura) / 2
    }
}

/**
 * POLIMORFISMO CON INTERFACES: Define un contrato que las clases deben cumplir. Las interfaces
 * permiten polimorfismo sin herencia de implementación.
 */
interface IAnimal {
    fun HacerSonido()
    fun getNombre(): String
}

/**
 * POLIMORFISMO: Implementa la interfaz IAnimal con comportamiento específico de perro. Diferentes
 * clases pueden implementar la misma interfaz de manera distinta.
 */
class Perro(private val nombre: String) : IAnimal {
    /** Implementación específica del sonido de un perro */
    override fun HacerSonido() {
        println("Guau!")
    }
    override fun getNombre() = nombre
}

/**
 * POLIMORFISMO: Implementa la interfaz IAnimal con comportamiento específico de gato. Demuestra
 * cómo el polimorfismo permite tratar diferentes objetos de manera uniforme.
 */
class Gato(private val nombre: String) : IAnimal {
    /** Implementación específica del sonido de un gato */
    override fun HacerSonido() {
        println("Miau!")
    }
    override fun getNombre() = nombre
}
