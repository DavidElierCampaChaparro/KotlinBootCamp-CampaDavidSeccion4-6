package spices

fun main (args: Array<String>) {
    delegate()

    val spiceCabinet  = listOf(SpiceContainer(Curry("Yellow Curry", "mild")),
        SpiceContainer(Curry("Red Curry", "medium")),
        SpiceContainer(Curry("Green Curry", "spicy")))
}

enum class Color(val rgb: Int) {
    RED(0xFF0000), GREEN(0x00FF00), BLUE(0x0000FF), YELLOW(0xFFFF00);
}

interface SpiceColor {
    val color: Color
}

object YellowSpiceColor : SpiceColor {
    override val color: Color = Color.YELLOW
}


abstract sealed class Spice (var name: String, var spiciness: String = "mild", spiceColor: SpiceColor) {
    val heat: Int
        get() = when (spiciness) {
            "mild" -> 1
            "normal" -> 3
            "hot" -> 5
            else -> 0
        }

    init {
        println("Spice created -> name: $name, spiciness: $spiciness, heat: $heat")
    }

    abstract fun prepareSpice()

}

interface Grinder {
    fun grind()
}

class Curry(name: String, spiciness: String, color: SpiceColor = YellowSpiceColor) : Spice(name, spiciness, color), Grinder {
    override fun prepareSpice() {
        grind()
    }

    override fun grind() {
        println("Grinding the curry into powder")
    }
}

data class SpiceContainer(val spice: Spice) {
    val label:String = spice.name

}
















fun delegate() {
    val pleco = Plecostomus()
    println("Fish has has color ${pleco.color}")
    pleco.eat()
}

interface FishAction {
    fun eat()
}

interface FishColor {
    val color: String
}

object GoldColor : FishColor {
    override val color = "gold"
}

class PrintingFishAction(val food: String) : FishAction {
    override fun eat() {
        println(food)
    }
}

class Plecostomus (fishColor: FishColor = GoldColor):
    FishAction by PrintingFishAction("eat a lot of algae"),
    FishColor by fishColor