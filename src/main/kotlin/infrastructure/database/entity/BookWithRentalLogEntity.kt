package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.entity

import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table.Books
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table.RentalLogs
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.dao.ImmutableEntityClass
import org.jetbrains.exposed.v1.dao.LongEntity
import org.jetbrains.exposed.v1.dao.LongEntityClass


class BookWithRentalLogEntity(id: EntityID<Long>) : LongEntity(id) {
    /*
     データの更新は禁止したいため、コンパニオンオブジェクトは ImmutableEntityClass を使用する
     */
    companion object : ImmutableEntityClass<Long, BookWithRentalLogEntity>(Books)

    //ここからデータ更新されないようにval
    val title by Books.title
    val author by Books.author
    val releaseDate by Books.releaseDate

    // リストに近い形式でレンタルログを取得
    val rentalLongs by RentalLogEntity referrersOn RentalLogs.book orderBy RentalLogs.rentalDatetime

    //  拡張プロパティとして、最新の未返却ログを取得
    val currentLog: RentalLogEntity?
        get() = rentalLongs.firstOrNull { it.returnDatetime == null } // 最新の未返却ログを取得
}