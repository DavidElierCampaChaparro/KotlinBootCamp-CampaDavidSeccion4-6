package directions

enum class Direction {
    NORTH, EAST, WEST, SOUTH, START, END
}

class Game {
    var path = mutableListOf(Direction.START)

    val north = { path.add(Direction.NORTH) }
    val south = { path.add(Direction.SOUTH) }
    val east  = { path.add(Direction.EAST) }
    val west  = { path.add(Direction.WEST) }

    val end = {
        path.add(Direction.END)
        println("game over")
        println(path)
        path.clear()
        false
    }
}

//fun main() {
//    val game = Game()
//
//    println(game.path)
//
//    game.north()
//    game.east()
//    game.south()
//    game.west()
//    game.end()
//
//    println(game.path)
//}



