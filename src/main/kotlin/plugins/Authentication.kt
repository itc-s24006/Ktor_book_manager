package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.plugins.di.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.application.service.AuthenticationService
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.model.UserPrincipal
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.types.RoleType

 //認証に関連する設定を行う関数。
fun Application.configureAuthentication() {
    val service: AuthenticationService by dependencies

    install(Authentication) {
        // フォーム認証の設定
        form("user_login") {
            userParamName = "email"
            passwordParamName = "password"

            validate { credentials ->
                credentials.run {
                    // AuthenticationService クラスを使用してユーザーを認証
                    service.authenticate(name, password)
                }
            }

            challenge {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    "Invalid email or password."
                )
            }
        }

        // セッション認証の設定
        session<UserPrincipal>("user-session") {
            validate { session ->
                session
            }

            challenge {
                call.respond(
                    HttpStatusCode.Unauthorized,
                    "Session expired or invalid."
                )
            }
        }

        // 管理者専用のセッション認証の設定
        session<UserPrincipal>("admin-session") {
            validate { session ->
                session.takeIf {
                    it.roleType == RoleType.Admin
                }
            }

            challenge {
                call.respond(
                    HttpStatusCode.Forbidden,
                    "Admin access required."
                )
            }
        }
    }

    routing {
        // ユーザーログインのルーティング
        authenticate("user_login") {
            post("/login") {
                val principal = call.principal<UserPrincipal>()
                    ?: return@post call.respond(
                        HttpStatusCode.InternalServerError,
                        "No principal found."
                    )
                call.sessions.set(principal)
                call.respond(
                    HttpStatusCode.OK,
                    "Login successful."
                )
            }
        }
    }
}