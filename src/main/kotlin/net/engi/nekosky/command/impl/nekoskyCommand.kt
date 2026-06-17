package net.engi.nekosky.command.impl

import com.github.stivais.commodore.Commodore
import net.engi.nekosky.utils.ChatUtils

object nekoskyCommand {
    val nekoskyCommand = Commodore("nekosky", "ns") {
        runs {
            ChatUtils.sendCommand("/visit legends833")
        }
    }
}