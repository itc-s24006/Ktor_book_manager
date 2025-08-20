package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.repository

import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.domain.model.RentalInfo

interface RentalRepository {
    fun find(id:Long): RentalInfo?

    //id は任意の値を入れつつ、登録時には無視して OK
    fun startRental(rental: RentalInfo): RentalInfo
    //ここでの id は、RentalLogs のプライマリキーとしての id
    fun endRental(rental: RentalInfo): RentalInfo
}