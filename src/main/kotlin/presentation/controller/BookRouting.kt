package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.controller

import io.ktor.http.HttpStatusCode
import io.ktor.resources.*
import io.ktor.server.plugins.di.*
import io.ktor.server.resources.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.application.service.BookService
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.form.BookInfo
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.form.GetBookDetailResponse
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.form.GetBookListResponse

fun Route.bookRouting() {
    val service: BookService by application.dependencies

    // 書籍の一覧を取得するエンドポイント
    get<Books.List> { params ->
        val books = service.getList().map(::BookInfo)
        call.respond(GetBookListResponse(books))
    }

    // 書籍の詳細を取得するエンドポイント
    // パスパラメータから書籍IDを取得し、そのIDに対応する書籍の詳細を取得します。
    // 書籍が存在しない場合は 404 Not Found を返します。
    get<Books.Detail> { params ->
        val book = service.getDetail(params.id)
            ?: return@get call.respond(HttpStatusCode.NotFound)
        call.respond(GetBookDetailResponse(book))
    }
}

@Resource("/books")
class Books {
    @Resource("/list")
    class List(val books: Books = Books())

    @Resource("/detail/{id}")
    class Detail(val books: Books = Books(), val id: Long)
}