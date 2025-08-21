package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.server.application.Application
import io.ktor.util.logging.KtorSimpleLogger
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table.Books
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table.RentalLogs
import jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.infrastructure.database.table.Users
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.migration.MigrationUtils

/**
 * Ktorアプリケーションのデータベース設定を行う関数
 *
 * データベース接続を確立し、必要なテーブルを作成する
 */
fun Application.configureDatabase() {
    Database.connect(
        url = environment.config.property("database.url").getString(),
        driver = environment.config.property("database.driver").getString(),
        user = environment.config.property("database.user").getString(),
        password = environment.config.property("database.password").getString()
    )
    transaction {
        //SchemaUtils   exposedのクラス
/*              マイグレーション  exposedとの差異を検出して、必要なテーブルを作成する(アプリケーション起動時に実行)
                テーブルが存在しない場合 → 作成する
                テーブルが存在する場合 → 何もしない*/
        SchemaUtils.create(
            Books, Users, RentalLogs
        )
        //差分を検出するSQLを生成して、差分リストを取得する
        val logger = KtorSimpleLogger("Migration")
        val statements = MigrationUtils.statementsRequiredForDatabaseMigration(
            Books, Users, RentalLogs
        )
        //空じゃなければ、マイグレーションを実行する
        statements.forEach {
            logger.info("Executing statement: $it")
            exec(it)
        }
    }
}