package archives.tater.dyedvoid.registry;

import archives.tater.dyedvoid.DyedVoid;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;


public class DyedVoidSounds {
    private static SoundEvent register(String path) {
        Identifier identifier = DyedVoid.id(path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    private static Holder<SoundEvent> registerHolder(String path) {
        Identifier identifier = DyedVoid.id(path);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static final SoundEvent FILL_VOID_BOTTLE = register("fill_void_bottle");
    public static final Holder<SoundEvent> VOID_BLOCK_PLACE = registerHolder("place_void_block");

    public static void init() {}
}
