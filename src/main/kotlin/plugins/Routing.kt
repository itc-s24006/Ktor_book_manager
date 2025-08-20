package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.server.resources.Resources
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.AuthenticationStrategy
import io.ktor.server.auth.authenticate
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
        authenticate("user-session", strategy = AuthenticationStrategy.Required) {
            bookRouting()
            rentalRouting()

            authenticate("admin-session", strategy = AuthenticationStrategy.Required) {
                adminBookRouting()
            }
        }

    }

}