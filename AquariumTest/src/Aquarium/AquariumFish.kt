package Aquarium

abstract class AquariumFish {
    abstract val color: String
    val xd: String = "xd"
}

class Shark: AquariumFish(), FishAction {
    override val color = "gray"
    override fun eat() {
        println("hunt and eat fish")
    }
}

class Plecostomus: AquariumFish(), FishAction {
    override val color = "gold"
    override fun eat() {
        println("much of algae")
    }

}

interface FishAction {
    fun eat()

}