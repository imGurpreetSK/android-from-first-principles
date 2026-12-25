import java.net.URI

// region network
// This class is a stand-in for a socket after the TCP and TLS handshakes.
class Connection {
    fun send(request: Request): Response = Response(request.url.path)
}

// A real connect costs a DNS lookup, a TCP handshake and a TLS handshake. This fake counts each connect.
class FakeNetwork {
    var connectCount = 0
        private set

    fun connect(url: URI): Connection {
        connectCount++
        return Connection()
    }
}
// endregion

// region client
class NaiveClient(private val network: FakeNetwork, private val interceptors: List<Interceptor> = emptyList()) {
    fun execute(request: Request): Response {
        // The app interceptors run first. The last interceptor sends the request on the network.
        val all = interceptors + Interceptor { chain -> connect(chain.request.url).send(chain.request) }
        return Chain(all, 0, request).proceed(request)
    }

    // Each call opens a new connection, also after an earlier call to the same host ends.
    private fun connect(url: URI): Connection = network.connect(url)
}
// endregion
