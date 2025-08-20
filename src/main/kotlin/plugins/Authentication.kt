package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.form
import io.ktor.server.auth.principal
import io.ktor.server.auth.session
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.application.service.AuthenticationService
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.model.UserPrincipal
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.types.RoleType

fun Application.configureAuthentication() {
    val service : AuthenticationService by dependencies

    install(Authentication) {
        form("user_login"){
            userParamName = "email"
            passwordParamName = "password"

            validate { credentials ->
                credentials.run {
                    service.authenticate(name, password)
                }
            }

            challenge {
                // 認証に失敗した場合のレスポンスを設定
                call.respond(
                    HttpStatusCode.Unauthorized,
                    "Invalid email or password."
                )
            }
        }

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

        // 管理者用のセッション認証
        session<UserPrincipal>("admin-session") {
            validate { session ->
                session.takeIf { it.roleType == RoleType.Admin }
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