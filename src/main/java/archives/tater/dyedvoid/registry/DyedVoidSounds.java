package archives.tater.dyedvoid.registry;

import archives.tater.dyedvoid.DyedVoid;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;


public class DyedVoidSounds {
    private static SoundEvent register(String path) {
        Identifier identifier = DyedVoid.id(path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    private static Holder<SoundEvent> registerHolder(String path) {
        Identifier identifier = DyedVoid.id(path);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    private static ResourceKey<BlockSoundSet> createBlockSet(String path) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, DyedVoid.id(path));
    }

    public static final SoundEvent FILL_VOID_BOTTLE = register("fill_void_bottle");
    public static final Holder<SoundEvent> VOID_BLOCK_PLACE = registerHolder("place_void_block");

    public static final ResourceKey<BlockSoundSet> VOID_BLOCK_SOUND_GROUP = createBlockSet("void");

    public static void bootstrap(BootstrapContext<BlockSoundSet> registry) {
        registry.register(VOID_BLOCK_SOUND_GROUP, new BlockSoundSet(
                0.05f,
                0.7f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(VOID_BLOCK_PLACE),
                Optional.empty(),
                Optional.empty()
        ));
    }

    public static void init() {}
}
