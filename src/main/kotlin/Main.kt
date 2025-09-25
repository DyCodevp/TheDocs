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

open class Empleado(private val nombre: String, private val salario: Double) {
    open fun mostrarInformacion() {
        println("Informacion del empleado: \n Nombre: $nombre\n Salario: $salario")
    }
}

class Gerente(
        private val nombre: String,
        private val salario: Double,
        private val bonificacion: Int
) : Empleado(nombre, salario) {
    override fun mostrarInformacion() {
        println(
                "Informacion del gerente: \n Nombre: $nombre\n Salario: $salario\n Bonificacion: $bonificacion"
        )
    }
}

class Desarrollador(
        private val nombre: String,
        private val salario: Double,
        private val lenguaje: String
) : Empleado(nombre, salario) {
    override fun mostrarInformacion() {
        println(
                "Informacion del Desarrollador: \n Nombre: $nombre\n Salario: $salario\n Lenguaje: $lenguaje"
        )
    }
}

class Calculadora {
    fun sumar(a: Int, b: Int): Int {
        return a + b
    }
    fun sumar(a: Int, b: Int, c: Int): Int {
        return a + b + c
    }
    fun sumar(a: Double, b: Double): Double {
        return a + b
    }
}

abstract class Figura {
    abstract fun calcularArea(): Double
}

class Cuadrado(private val lado: Double) : Figura() {
    override fun calcularArea(): Double {
        return lado * lado
    }
}

class Triangulo(private val base: Double, private val altura: Double) : Figura() {
    override fun calcularArea(): Double {
        return (base * altura) / 2
    }
}

interface IAnimal {
    fun HacerSonido()
    fun getNombre(): String
}

class Perro(private val nombre: String) : IAnimal {
    override fun HacerSonido() {
        println("Guau!")
    }
    override fun getNombre() = nombre
}

class Gato(private val nombre: String) : IAnimal {
    override fun HacerSonido() {
        println("Miau!")
    }
    override fun getNombre() = nombre
}
