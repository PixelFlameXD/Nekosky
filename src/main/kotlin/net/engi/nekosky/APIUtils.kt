package net.engi.nekosky.utils

import com.google.gson.JsonParser
import net.minecraft.client.Minecraft
import org.apache.http.client.methods.HttpGet
import org.apache.http.client.methods.HttpPost
import org.apache.http.client.methods.HttpPut
import org.apache.http.entity.StringEntity
import org.apache.http.impl.client.HttpClients
import org.apache.http.util.EntityUtils
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.util.*


object APIUtils {
    @Throws(IOException::class)
    fun getProfileInfo(token: String?): Array<String> {
        try {
            val client = HttpClients.createDefault()
            val request = HttpGet("https://api.minecraftservices.com/minecraft/profile")
            request.setHeader("Authorization", "Bearer " + sanitize(token))
            val response = client.execute(request)
            val jsonString = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8)
            val jsonObject = JsonParser.parseString(jsonString).getAsJsonObject()
            val IGN = jsonObject.get("name").getAsString()
            val UUID = jsonObject.get("id").getAsString()
            println(jsonString)
            return arrayOf<String>(IGN!!, UUID!!)
        } catch (e: Exception) {
            throw RuntimeException()
        }
    }

    fun sanitize(token: String?): String {
        token ?: return ""
        var sanitized = token.trim().removePrefix("token:").trim()
        val uuidPattern = Regex(":[0-9a-fA-F-]{8,}\$")
        sanitized = sanitized.replace(uuidPattern, "")
        sanitized = sanitized.trimEnd(')', ' ', '\n', '\r', '\t')
        return sanitized
    }


    fun validateSession(token: String?): Boolean {
        try {
            val profileInfo = getProfileInfo(token)
            val ign = profileInfo[0]
            var uuidString = profileInfo[1]

            if (uuidString.length == 32) {
                uuidString = uuidString.substring(0, 8) + "-" +
                        uuidString.substring(8, 12) + "-" +
                        uuidString.substring(12, 16) + "-" +
                        uuidString.substring(16, 20) + "-" +
                        uuidString.substring(20)
            }

            val uuid = UUID.fromString(uuidString)

            return ign == Minecraft.getInstance().getUser()
                .getName() && uuid == Minecraft.getInstance().getUser().getProfileId()
        } catch (e: Exception) {
            return false
        }
    }

    fun changeSkin(url: String?, token: String?): Int {
        try {
            val client = HttpClients.createDefault()
            val request = HttpPost("https://api.minecraftservices.com/minecraft/profile/skins")
            request.setHeader("Authorization", "Bearer " + token)
            request.setHeader("Content-Type", "application/json")
            val jsonString = String.format("{ \"variant\": \"classic\", \"url\": \"%s\"}", url)
            request.setEntity(StringEntity(jsonString))
            val response = client.execute(request)
            return response.getStatusLine().getStatusCode()
        } catch (e: Exception) {
            return -1
        }
    }

    fun changeName(newName: String?, token: String?): Int {
        try {
            val client = HttpClients.createDefault()
            val request = HttpPut("https://api.minecraftservices.com/minecraft/profile/name/" + newName)
            request.setHeader("Authorization", "Bearer " + token)
            val response = client.execute(request)
            return response.getStatusLine().getStatusCode()
        } catch (e: Exception) {
            return -1
        }
    }
}