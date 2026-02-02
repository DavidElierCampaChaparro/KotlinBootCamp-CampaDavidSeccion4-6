package Aquarium

class Fish (val friendly: Boolean = true, volumeNeeded: Int) {
    val size: Int

    init {
        println("first init block")
    }

    constructor(): this(true, 0){
        println("running secondary constructor")
    }

    init {
        if(friendly){
            size = volumeNeeded
        } else {
            size = volumeNeeded * 2
        }
    }

    fun fishExample(){
        val fish = Fish(true, 20)
        println("Is this fish friendly? ${fish.friendly}. It needs volume ${fish.size}")
    }


}