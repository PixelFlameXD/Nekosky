package net.engi.nekosky.misc

import net.engi.nekosky.Nekosky
import net.engi.nekosky.utils.APIUtils
import net.engi.nekosky.utils.SessionUtils
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.EditBox
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.gui.screens.TitleScreen
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen
import net.minecraft.client.input.CharacterEvent
import net.minecraft.client.input.KeyEvent
import net.minecraft.network.chat.Component
import java.io.IOException

class LoginScreen : Screen(Component.literal("")) {
    private var sessionField: EditBox? = null
    private var loginButton: Button? = null
    private var restoreButton: Button? = null

    override fun init() {
        val centerX = this.width / 2
        val centerY = this.height / 2

        sessionField = EditBox(
            this.font,
            centerX - 100,
            centerY,
            200,
            20,
            Component.literal("Session Input")
        )
        sessionField!!.setMaxLength(32767)
        sessionField!!.setValue("")
        sessionField!!.setFocused(true)
        this.addWidget<EditBox>(sessionField!!)

        loginButton = Button.builder(Component.literal("Login"), Button.OnPress { button: Button? ->
            val sessionInput = sessionField!!.getValue().trim { it <= ' ' }
            if (!sessionInput.isEmpty()) {
                try {
                    val sessionInfo: Array<String> = APIUtils.getProfileInfo(sessionInput)
                    println(sessionInfo)

                    SessionUtils.session = (SessionUtils.createSession(sessionInfo[0], sessionInfo[1], sessionInput))

                    restoreButton!!.active = true
                } catch (e: IOException) {
                } catch (e: RuntimeException) {
                }
            } else {

            }
        }
        ).bounds(centerX - 100, centerY + 25, 97, 20).build()
        this.addRenderableWidget<Button>(loginButton!!)


        restoreButton = Button.builder(Component.literal("Restore"), Button.OnPress { button: Button? ->
            SessionUtils.restoreSession()

            loginButton!!.active = true
            restoreButton!!.active = false
        }).bounds(centerX + 3, centerY + 25, 97, 20).build()
        this.addRenderableWidget<Button>(restoreButton!!)


        val backButton = Button.builder(Component.literal("Back"), Button.OnPress{ button: Button? ->
            checkNotNull(this.minecraft)
            this.minecraft.gui.setScreen(JoinMultiplayerScreen(TitleScreen()))
        }).bounds(centerX - 100, centerY + 50, 200, 20).build()
        this.addRenderableWidget<Button>(backButton!!)

        if (Nekosky.currentSession!!.equals(Nekosky.originalSession)) {
            restoreButton!!.active = false
        }
    }

    override fun extractRenderState(context: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {

        super.extractRenderState(context, mouseX, mouseY, delta)

        sessionField!!.extractRenderState(context, mouseX, mouseY, delta)
    }

    override fun keyPressed(input: KeyEvent): Boolean {
        if (sessionField!!.keyPressed(input) || sessionField!!.isActive()) {
            return true
        }
        return super.keyPressed(input)
    }

    override fun charTyped(input: CharacterEvent): Boolean {
        if (sessionField!!.charTyped(input)) {
            return true
        }
        return super.charTyped(input)
    }
}