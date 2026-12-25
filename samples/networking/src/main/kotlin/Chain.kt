import java.net.URI

// These classes are small stand-ins for okhttp3.Request and okhttp3.Response.
data class Request(val url: URI)

data class Response(val body: String)

// region chain
fun interface Interceptor {
    fun intercept(chain: Chain): Response
}

// As in RealInterceptorChain, a chain holds the full list and the index of the next interceptor.
class Chain(private val interceptors: List<Interceptor>, private val index: Int, val request: Request) {
    fun proceed(request: Request): Response {
        // The next interceptor gets a chain that starts after it.
        val next = Chain(interceptors, index + 1, request)
        return interceptors[index].intercept(next)
    }
}
// endregion
