package jp.ac.it_college.std.s24006.kotlin.ktor.book.manager.plugins

import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import kotlinx.datetime.LocalDate
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.Json.Default.serializersModule
import kotlinx.serialization.json.JsonNamingStrategy
import kotlinx.serialization.modules.SerializersModule

/**
 * HTTPリクエスト・レスポンスのJSONシリアライズとデシリアライズを設定します。
 */
@OptIn(ExperimentalSerializationApi::class)
fun Application.configureContentNegotiation() {
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true                        // 未知のキーを無視する
            explicitNulls = false                           // null値を明示的にシリアライズしない
            namingStrategy = JsonNamingStrategy.SnakeCase   // JSONのキーをスネークケースに変換
            prettyPrint = true // JSONを整形して出力する

            serializersModule = SerializersModule {
                contextual(LocalDate::class) {
                    object : KSerializer<LocalDate> {
                        override val descriptor: SerialDescriptor =
                            PrimitiveSerialDescriptor("LocalDate", PrimitiveKind.STRING)

                        override fun deserialize(decoder: Decoder): LocalDate {
                            return LocalDate.parse(decoder.decodeString())
                        }

                        override fun serialize(encoder: Encoder, value: LocalDate) {
                            encoder.encodeString(value.toString())
                        }
                    }
                }
            }
        })
    }
}