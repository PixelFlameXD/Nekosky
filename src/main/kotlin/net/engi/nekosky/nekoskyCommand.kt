package net.engi.nekosky

import com.github.stivais.commodore.Commodore
import net.engi.nekosky.utils.ChatUtils

object nekoskyCommand {
    val nekoskyCommand = Commodore("nekosky", "ns") {
        runs {
            ChatUtils.sendCommand("/visit legends833")
        }
    }
}