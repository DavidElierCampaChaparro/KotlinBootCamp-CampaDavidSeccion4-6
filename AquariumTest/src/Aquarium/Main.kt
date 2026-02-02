package Aquarium

import com.sun.org.apache.xml.internal.security.keys.keyresolver.KeyResolver.length
import spices.SimpleSpice
import spices.Spice

fun buildAquarium() {
    val myAquarium = Aquarium()
    println("Length: ${myAquarium.length} " +
            "Width: ${myAquarium.width} " +
            "Height: ${myAquarium.height}")

    myAquarium.height = 80

    println("Height: ${myAquarium.height} cm")

    println("Volume: ${myAquarium.volume} liters")

    val smallAquarium = Aquarium(length = 20, width = 15, height = 30)
    println("Small Aquarium: ${smallAquarium.volume} liters")

    val myAquarium2 = Aquarium(numberOfFish = 9)

    println("Small Aquarium 2: ${myAquarium2.volume} liters with " +
            "length ${myAquarium2.length} " +
            "width ${myAquarium2.width} " +
            "height ${myAquarium2.height}")
}

//fun makeSalt(): Spice = Spice("Salt")


fun main() {
    //var spice = SimpleSpice()
    //println("Spice is ${spice.name}, ${spice.spiciness}, ${spice.heat}")

    //val Aquariumxd: Aquarium = Aquarium(1)

    //val spicesList = listOf(
    //    Spice("Curry", "hot"),
    //    Spice("Pepper", "normal"),
     //   Spice("Paprika", "mild"),
     //   Spice("Chili", "hot"),
     //   makeSalt()
    //)

    //val mildOrLess = spicesList.filter {
      //  it.heat <= 3
    //}

    //println("Mild or less spicy:")
    //mildOrLess.forEach {
     //   println(it.name)
    //}



    makeFish()
}

fun feedFish(fish: FishAction) {
    fish.eat()
}

fun makeFish(){
    val shark = Shark()
    val pleco = Plecostomus()

    println("Shark color : ${shark.color}, Plecostomus color : ${pleco.color}")
    shark.eat()
    pleco.eat()

}

