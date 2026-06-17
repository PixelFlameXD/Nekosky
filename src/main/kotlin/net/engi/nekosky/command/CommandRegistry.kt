package net.engi.nekosky.command

import com.github.stivais.commodore.Commodore
import net.engi.nekosky.command.impl.nekoskyCommand
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback

object CommandRegistry {

    private val commands: ArrayList<Commodore> = arrayListOf(
        nekoskyCommand.nekoskyCommand
    )

    fun register(){
        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            for (command in commands) {
                command.register(dispatcher)
            }
        }
    }
}