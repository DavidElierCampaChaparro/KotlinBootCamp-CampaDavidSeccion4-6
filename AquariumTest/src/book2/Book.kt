package book2

import com.sun.jdi.IntegerType


fun main (){
    val bookxd = Book("Caballeros", "David", 2022)
    val titleAndAuthor: Pair<String, String> = bookxd.title to bookxd.author

    var allBooks: Set<Book> = mutableSetOf(Book("libro1", "david", 2002),
                                            Book("libro2", "david2", 2003),
                                            Book("libro3", "david3", 2004),
                                            Book("libro4", "david4", 2005),)

    val library: Map<String, Set<Book>> =
        mapOf("David Campa" to allBooks)

    val libro1 = library.any { (_, books) ->
        books.any { it.title == "libro1" }
    }

    println("La libreria tiene libro1? $libro1")

    val moreBooks: MutableMap<String, String> = mutableMapOf("Clean Code" to "Robert C. Martin")

    val author = moreBooks.getOrPut("libro2") {"campa"}

    println("Author: $author")
    println(moreBooks.get("David Campa"))
}

class Book(val title: String, val author: String, val year: Int, var pages: Int = 100) {

    companion object Constants {
        const val BASE_URL = "LIBROS.COM"
    }

    fun titleAndAuthor(): Pair<String, String> {
        return Pair(title, author)
    }

    fun titleAuthorAndYear(): Triple<String, String, Int> {
        return Triple(title, author, year)
    }

    fun canBorrow(booksBorrowed: Int): Boolean {
        return booksBorrowed < MAX_BOOKS
    }

    fun printUrl() {
        println(Constants.BASE_URL + title + ".html")
    }
}

const val MAX_BOOKS = 50


fun Book.weight(): Double {  return (pages * 1.5)}

fun Book.tornPages(torn: Int) =  pages - torn

class Puppy {
    fun playWithBook(book: Book) {
        val torn:Int = (1..20).random()
        book.tornPages(torn)
    }
}



