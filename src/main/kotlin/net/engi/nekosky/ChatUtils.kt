package net.engi.nekosky.utils

import net.engi.nekosky.Nekosky
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Style
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor
import net.minecraft.ChatFormatting

object ChatUtils {

    val prefix: Component
        get() {
            val bracketColor = 0xCD998E
            val textColor = 0xB8E6FF

            val builder = Component.literal("")
                .append(Component.literal("[").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(bracketColor))))
                .append(Component.literal("Nekosky").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(textColor))))
                .append(Component.literal("] ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(bracketColor))))

            return builder
        }

    fun send(message: String) {
        sendMessage(Component.literal(message))
    }

    fun warn(message: String) {
        sendMessage(
            Component.literal(message).setStyle(Style.EMPTY.withColor(ChatFormatting.GOLD))
        )
    }

    fun error(message: String) {
        sendMessage(
            Component.literal(message).setStyle(Style.EMPTY.withColor(ChatFormatting.RED))
        )
    }

    //Sends a chat message as the Player.
    fun sendChatMessage(message: Any) {
        Nekosky.mc.execute { Nekosky.mc.player?.connection?.sendChat(message.toString()) }
    }

    //Sends a command as the Player.
    fun sendCommand(command: String) {
        Nekosky.mc.execute { Nekosky.mc.player?.connection?.sendCommand(command) }
    }

    private fun sendMessage(content: Component) {
        Minecraft.getInstance().execute {
            //if (mc.gui != null) mc.gui.chat.addMessage(prefix.copy().append(content))
            Nekosky.mc.gui.hud.chat.addClientSystemMessage(prefix.copy().append(content))
        }
    }
}
