package spices

class SimpleSpice() {
    var name: String = "curry"
    val spiciness = "mild"

    val heat: Int
        get() { if (spiciness.equals("mild")) return 5 else return 0 }


}