package net.engi.nekosky

import net.engi.nekosky.utils.SessionUtils

import net.fabricmc.api.ModInitializer
import net.minecraft.client.Minecraft
import net.minecraft.client.User
import org.slf4j.LoggerFactory

object Nekosky : ModInitializer {
	private val logger = LoggerFactory.getLogger("nekosky")

	val mc: Minecraft = Minecraft.getInstance()

	var originalSession: User? = null
	var currentSession: User? = null
	var overrideSession: Boolean = false
	var isSessionValid: Boolean? = null
	var hasValidationStarted: Boolean = false

	override fun onInitialize() {
		logger.info("Hello Fabric world!")

		CommandRegistry.register()

		originalSession = SessionUtils.session
		currentSession = originalSession
		overrideSession = true


	}
}