package dev.sirpaws.jeimappingissue;

import mezz.jei.api.IModPlugin;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

public class JeiEntrypoint implements IModPlugin {
    @Override
    public @NotNull Identifier getPluginUid() {
        return Identifier.of(JeiMappingIssue.MOD_ID, "example");
    }
}
