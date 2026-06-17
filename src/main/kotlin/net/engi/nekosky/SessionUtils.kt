package net.engi.nekosky.utils

import net.engi.nekosky.Nekosky
import net.minecraft.client.Minecraft
import net.minecraft.client.User
import java.util.Optional
import java.util.UUID

object SessionUtils {
    //val username: String?
        //get() = Minecraft.getInstance().getUser().getName()

    var session: User?
        get() = Minecraft.getInstance().getUser()
        set(session) {
            Nekosky.currentSession = session
        }

    fun createSession(username: String, uuidString: String, ssid: String): User {
        var uuidString = uuidString
        if (uuidString.length == 32) {
            uuidString = uuidString.substring(0, 8) + "-" +
                    uuidString.substring(8, 12) + "-" +
                    uuidString.substring(12, 16) + "-" +
                    uuidString.substring(16, 20) + "-" +
                    uuidString.substring(20)
        }


        return User(
            username,
            UUID.fromString(uuidString),
            ssid,
            Optional.empty<String?>(),
            Optional.empty<String?>(),
        )
    }

    fun restoreSession() {
        Nekosky.currentSession = Nekosky.originalSession
    }
}