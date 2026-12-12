package com.aizistral.nochatreports.common.mixins.client;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPacketListener.class)
public interface AccessorClientPacketListener {

	@Accessor("suggestionsProvider")
	public ClientSuggestionContext getClientSuggestionProvider();
}
