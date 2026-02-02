package Aquarium.generics

open class WaterSupply(var needsProcessed: Boolean)

class TapWater : WaterSupply(true) {
    fun addChemicalCleaners(){
        needsProcessed = false
    }


}

class FishStoreWater : WaterSupply(false)

class LakeWater : WaterSupply(true){
    fun filter(){
        needsProcessed = false
    }
}

class Aquarium<out T : WaterSupply>(val waterSupply: T) {

    fun addWater(cleaner: Cleaner<T>){
        if (waterSupply.needsProcessed){
            cleaner.clean(waterSupply)
        }
        println("adding water from $waterSupply")
    }
}

interface Cleaner <in T : WaterSupply> {
    fun clean(waterSupply: T)
}

class TapWaterCleaner : Cleaner<TapWater> {
    override fun clean(waterSupply: TapWater) {
        waterSupply.addChemicalCleaners()
    }

}


fun genericExample() {
    val aquarium = Aquarium<TapWater>(TapWater())
    aquarium.waterSupply.addChemicalCleaners()

    val cleaner = TapWaterCleaner()

    val aquarium2:Aquarium<LakeWater> = Aquarium(LakeWater())
    aquarium2.waterSupply.filter()
    aquarium.addWater(cleaner)
   // val aquarium = Aquarium<String>("hi")

}

