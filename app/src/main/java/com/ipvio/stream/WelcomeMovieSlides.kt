package com.ipvio.stream

import android.content.Context
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

private data class WelcomeMovie(val id: Int, val title: String, val year: String, val rating: Double, val backdrop: String?, val poster: String?)

@Composable
fun WelcomeMovieSlides(modifier: Modifier = Modifier) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    var movies by remember { mutableStateOf<List<WelcomeMovie>>(emptyList()) }
    var index by remember { mutableIntStateOf(0) }
    var loading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        Config.init(ctx)
        movies = withContext(Dispatchers.IO) { WelcomeMovieFeed.load(ctx, Config.TMDB_KEY) }
        loading = false
    }
    LaunchedEffect(movies) {
        if (movies.size > 1) while (true) { delay(6500); index = (index + 1) % movies.size }
    }
    val current = movies.getOrNull(index)
    val shape = RoundedCornerShape(20.dp)
    Box(modifier.clip(shape).background(Brush.linearGradient(listOf(Color(0xFF32111D), Color(0xFF10070B), Color(0xFF1B0A11))))) {
        if (current != null) {
            Crossfade(targetState = current, animationSpec = tween(650), label = "welcome-movie") { movie ->
                AsyncImage(model = movie.backdrop ?: movie.poster, contentDescription = movie.title, modifier = Modifier.fillMaxSize(), contentScale = androidx.compose.ui.layout.ContentScale.Crop)
            }
            Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(0f to Color(0xF510070B), 0.48f to Color(0xB510070B), 1f to Color(0x2210070B))))
            Column(Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                BasicText("EM DESTAQUE", style = TextStyle(color = Color(0xFFFF5578), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.8.sp))
                BasicText(current.title, style = TextStyle(color = Color.White, fontSize = 20.sp, lineHeight = 23.sp, fontWeight = FontWeight.ExtraBold), maxLines = 2)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (current.year.isNotBlank()) BasicText(current.year, style = TextStyle(color = Color.White.copy(alpha = .82f), fontSize = 12.sp))
                    BasicText("★  %.1f".format(java.util.Locale.US, current.rating), style = TextStyle(color = Color(0xFFFFD36A), fontSize = 12.sp, fontWeight = FontWeight.Bold))
                    BasicText("TMDB", style = TextStyle(color = Color.White.copy(alpha = .65f), fontSize = 10.sp))
                }
            }
            Row(Modifier.align(Alignment.TopEnd).padding(14.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(movies.size.coerceAtMost(8)) { i -> Box(Modifier.size(if (i == index % 8) 16.dp else 5.dp, 5.dp).clip(RoundedCornerShape(4.dp)).background(if (i == index % 8) Color(0xFFFF5578) else Color.White.copy(alpha = .55f))) }
            }
        } else {
            Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.Center) {
                BasicText("MOVIES PROXY", style = TextStyle(color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Black, letterSpacing = 1.4.sp))
                Spacer(Modifier.height(6.dp))
                BasicText(if (loading) "Preparando destaques de cinema…" else "Adicione uma chave TMDB em Configurações › Chaves API para carregar filmes, pôsteres e avaliações.", style = TextStyle(color = Color.White.copy(alpha = .78f), fontSize = 12.sp, lineHeight = 17.sp))
            }
        }
    }
}

private object WelcomeMovieFeed {
    private const val PREFS = "movies_proxy_welcome_movies"
    private const val CACHE = "popular_pt_br"
    private const val CACHE_TIME = "popular_pt_br_time"
    private val client = okhttp3.OkHttpClient.Builder().callTimeout(12, TimeUnit.SECONDS).connectTimeout(6, TimeUnit.SECONDS).readTimeout(8, TimeUnit.SECONDS).build()
    fun load(ctx: Context, key: String): List<WelcomeMovie> {
        val prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val cached = decode(prefs.getString(CACHE, null))
        val fresh = System.currentTimeMillis() - prefs.getLong(CACHE_TIME, 0L) < 24L * 60L * 60L * 1000L
        if (cached.isNotEmpty() && (fresh || key.isBlank())) return cached.shuffled()
        if (key.isBlank()) return cached.shuffled()
        return runCatching {
            val request = Request.Builder().url("https://api.themoviedb.org/3/movie/popular?api_key=$key&language=pt-BR&page=1&region=BR").header("Accept", "application/json").build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@use cached.shuffled()
                val body = response.body?.string() ?: return@use cached.shuffled()
                val array = JSONObject(body).optJSONArray("results") ?: return@use cached.shuffled()
                val parsed = buildList {
                    for (i in 0 until array.length()) {
                        val item = array.optJSONObject(i) ?: continue
                        val rating = item.optDouble("vote_average", 0.0)
                        val votes = item.optInt("vote_count", 0)
                        val title = item.optString("title").trim()
                        if (title.isBlank() || rating < 7.0 || votes < 100) continue
                        val date = item.optString("release_date")
                        add(WelcomeMovie(item.optInt("id"), title, date.take(4), rating,
                            item.optString("backdrop_path").takeIf { it.startsWith("/") }?.let { "https://image.tmdb.org/t/p/w1280$it" },
                            item.optString("poster_path").takeIf { it.startsWith("/") }?.let { "https://image.tmdb.org/t/p/w780$it" }))
                    }
                }.distinctBy { it.id }.shuffled().take(8)
                if (parsed.isNotEmpty()) { prefs.edit().putString(CACHE, encode(parsed)).putLong(CACHE_TIME, System.currentTimeMillis()).apply(); parsed } else cached.shuffled()
            }
        }.getOrDefault(cached.shuffled())
    }
    private fun encode(items: List<WelcomeMovie>): String = JSONArray().apply {
        items.forEach { m -> put(JSONObject().put("id", m.id).put("title", m.title).put("year", m.year).put("rating", m.rating).put("backdrop", m.backdrop).put("poster", m.poster)) }
    }.toString()
    private fun decode(raw: String?): List<WelcomeMovie> = runCatching {
        val a = JSONArray(raw ?: return emptyList())
        buildList { for (i in 0 until a.length()) { val o = a.getJSONObject(i); add(WelcomeMovie(o.optInt("id"), o.optString("title"), o.optString("year"), o.optDouble("rating"), o.optString("backdrop").takeIf { it.startsWith("https://") }, o.optString("poster").takeIf { it.startsWith("https://") })) } }
    }.getOrDefault(emptyList())
}
