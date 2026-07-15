package org.openeel.demo.demolaunchableappserver

import io.ktor.server.application.*
import io.ktor.server.html.respondHtml
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.html.*

fun Application.configureRouting() {
    routing {
        AppManifestRoute()
        Collections()

        get("/") {
            call.respondHtml {
                head {
                    title("Hello from Ktor!")
                }

                body {
                    h1 {
                        +"Demo Launchable App Server"
                    }

                    ul {
                        li {
                            a(href = "appmanifest.json") {
                                + "appmanifest.json"
                            }
                        }
                    }
                }
            }
        }

        get("/json/kotlinx-serialization") {
            call.respond(mapOf("hello" to "world"))
        }
    }
}