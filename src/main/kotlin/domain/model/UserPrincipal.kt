package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.model
/*
 * ユーザーを表すドメインモデル (機密情報込み)
 */
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.types.RoleType
import kotlinx.serialization.Serializable

@Serializable
data class UserPrincipal(
    val id: Long,
    val email: String,
    val password: String,
    val name: String,
    val roleType: RoleType,
)
