package fr.univparis8.essaisabonnements.data.remote

import android.content.Context
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

@Serializable
data class RateItem(
    val date: String? = null,
    val base: String? = null,
    val quote: String,
    val rate: Double
)

interface FrankfurterApi {
    @GET("v2/rates?quotes=USD,GBP,CHF,CAD,JPY")
    suspend fun getRates(): List<RateItem>
}

class DeviseRepository(private val context: Context) {
    private val prefs = context.getSharedPreferences("devise_cache_prefs", Context.MODE_PRIVATE)

    private val defaultRates = mapOf(
        "EUR" to 1.0,
        "USD" to 1.08,
        "GBP" to 0.84,
        "CHF" to 0.94,
        "CAD" to 1.48,
        "JPY" to 163.0
    )

    private val api: FrankfurterApi by lazy {
        val json = Json { ignoreUnknownKeys = true }
        Retrofit.Builder()
            .baseUrl("https://api.frankfurter.dev/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(FrankfurterApi::class.java)
    }

    suspend fun fetchAndCacheRates() {
        try {
            val rates = api.getRates()
            val editor = prefs.edit()
            rates.forEach { item ->
                editor.putFloat("rate_${item.quote}", item.rate.toFloat())
            }
            editor.putLong("last_fetch", System.currentTimeMillis())
            editor.apply()
        } catch (_: Exception) {
        }
    }

    fun getRate(devise: String): Double {
        if (devise == "EUR") return 1.0
        val cached = prefs.getFloat("rate_$devise", -1f)
        if (cached > 0f) {
            return cached.toDouble()
        }
        return defaultRates[devise] ?: 1.0
    }

    fun convertToEur(montant: Double, devise: String): Double {
        if (devise == "EUR") return montant
        val rate = getRate(devise)
        return if (rate > 0.0) montant / rate else montant
    }
}
