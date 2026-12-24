import java.net.URI
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class NaiveClientTest {
    private val network = FakeNetwork()

    @Test
    fun execute_returnsResponseOfConnection() {
        val client = NaiveClient(network)
        assertEquals(Response("/a"), client.execute(Request(URI("https://example.com/a"))))
    }

    @Test
    fun execute_runsAppInterceptorBeforeConnect() {
        val countsBeforeConnect = mutableListOf<Int>()
        val client = NaiveClient(
            network,
            listOf(Interceptor { chain -> countsBeforeConnect += network.connectCount; chain.proceed(chain.request) }),
        )
        client.execute(Request(URI("https://example.com/a")))
        assertEquals(listOf(0), countsBeforeConnect)
        assertEquals(1, network.connectCount)
    }

    @Test
    fun execute_sendsRequestThatAppInterceptorPassed() {
        val client = NaiveClient(
            network,
            listOf(Interceptor { chain -> chain.proceed(Request(chain.request.url.resolve("/b"))) }),
        )
        assertEquals(Response("/b"), client.execute(Request(URI("https://example.com/a"))))
    }
}
