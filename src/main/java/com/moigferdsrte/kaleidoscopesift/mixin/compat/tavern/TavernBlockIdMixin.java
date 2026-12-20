package com.moigferdsrte.kaleidoscopesift.mixin.compat.tavern;

import com.github.ysbbbbbb.kaleidoscopetavern.util.PortHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PortHelper.class)
abstract class TavernBlockIdMixin {
    // DrinkBlock only accepts a String and otherwise forces the Tavern namespace.
    @WrapOperation(method = "createBlockId", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/resources/Identifier;fromNamespaceAndPath(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/resources/Identifier;"))
    private static Identifier kaleidoscopeSift$resolveBottleId(String namespace, String path, Operation<Identifier> original) {
        return path.startsWith(KaleidoscopeSift.MOD_ID + ":") ? Identifier.parse(path) : original.call(namespace, path);
    }
}
