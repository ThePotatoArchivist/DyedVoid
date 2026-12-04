package archives.tater.dyedvoid.registry;

import archives.tater.dyedvoid.DyedVoid;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;

public class DyedVoidBlockSounds {
    public static final ResourceKey<BlockSoundSet> VOID = create("void");

    private static ResourceKey<BlockSoundSet> create(String path) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, DyedVoid.id(path));
    }

    public static void bootstrap(BootstrapContext<BlockSoundSet> registry) {
        registry.register(VOID, new BlockSoundSet(
                0.05f,
                0.7f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(DyedVoidSounds.VOID_BLOCK_PLACE),
                Optional.empty(),
                Optional.empty()
        ));
    }
}
