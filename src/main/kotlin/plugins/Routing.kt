package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.AuthenticationStrategy
import io.ktor.server.auth.authenticate
import io.ktor.server.resources.Resources
import io.ktor.server.routing.routing
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.controller.adminBookRouting
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.controller.bookRouting
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.presentation.controller.rentalRouting

fun Application.configureRouting() {
    install(Resources)
    /*
    rouging{}の中にauthenticate{}の中で呼び出したroutingは、
    ログイン前は権限なしでアクセスできない、ログイン後はセッションを保持してアクセスできる　
    という仕様になる。
    プロパティで指定した権限が付与される
    */
    routing {
        // strategy に Required を指定すると、ネストした authenticate で外側から順に認証情報をチェックします。
        authenticate("user-session" ,strategy = AuthenticationStrategy.Required) {
            bookRouting()
            rentalRouting()

            // 講義では一切解説していないので、この管理者権限についての authenticate ブロックを
            // ネストせずに user-session と同レベルで並列に並べてもOKです。
            authenticate("admin-session", strategy = AuthenticationStrategy.Required) {
                adminBookRouting()
            }
        }
    }
}