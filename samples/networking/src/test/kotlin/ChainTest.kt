import java.net.URI
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ChainTest {
    private val request = Request(URI("https://example.com/a"))

    @Test
    fun proceed_runsEachInterceptorInListOrder() {
        val log = mutableListOf<String>()
        val interceptors = listOf(
            Interceptor { chain -> log += "first"; chain.proceed(chain.request) },
            Interceptor { chain -> log += "second"; chain.proceed(chain.request) },
            Interceptor { chain -> log += "last"; Response(chain.request.url.path) },
        )
        val response = Chain(interceptors, 0, request).proceed(request)
        assertEquals(listOf("first", "second", "last"), log)
        assertEquals(Response("/a"), response)
    }

    @Test
    fun proceed_givesNextInterceptorTheRequestThatEarlierInterceptorPassed() {
        val interceptors = listOf(
            Interceptor { chain -> chain.proceed(Request(chain.request.url.resolve("/b"))) },
            Interceptor { chain -> Response(chain.request.url.path) },
        )
        assertEquals(Response("/b"), Chain(interceptors, 0, request).proceed(request))
    }
}
