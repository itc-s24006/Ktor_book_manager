package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table
//データを削除しない方向で管理する

import org.jetbrains.exposed.v1.core.dao.id.LongIdTable
import org.jetbrains.exposed.v1.datetime.datetime

object RentalLogs : LongIdTable("rental_logs") {
    val book = reference("book_id", Books) //bookエンティティと紐付ける
    val user = reference("user_id", Users)
    val rentalDatetime = datetime("rental_datetime") //貸出日時
    val returnDeadline = datetime("return_deadline") //返却期限
    val returnDatetime = datetime("return_datetime").nullable() //返却日時(これだけnullを入れることができる)
}