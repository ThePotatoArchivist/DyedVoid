package archives.tater.dyedvoid.registry;

import archives.tater.dyedvoid.DyedVoid;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.SulfurCubeArchetype;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import static net.minecraft.world.entity.SulfurCubeArchetype.AttributeEntry.add;
import static net.minecraft.world.entity.SulfurCubeArchetype.AttributeEntry.multiply;

public class DyedVoidSulfurCubes {
    public static final ResourceKey<SulfurCubeArchetype> NO_GRAVITY = create("no_gravity");

    private static ResourceKey<SulfurCubeArchetype> create(String path) {
        return ResourceKey.create(Registries.SULFUR_CUBE_ARCHETYPE, DyedVoid.id(path));
    }

    private static Holder<SulfurCubeArchetype> register(BootstrapContext<SulfurCubeArchetype> registry, ResourceKey<SulfurCubeArchetype> key, Function<ResourceKey<SulfurCubeArchetype>, SulfurCubeArchetype> factory) {
        return registry.register(key, factory.apply(key));
    }

    public static void bootstrap(BootstrapContext<SulfurCubeArchetype> registry) {
        var items = registry.lookup(Registries.ITEM);

        register(registry, DyedVoidSulfurCubes.NO_GRAVITY, key -> new SulfurCubeArchetype(
                items.getOrThrow(DyedVoidItemTags.SULFUR_CUBE_ARCHETYPE_NO_GRAVITY),
                List.of(
                        multiply(Attributes.GRAVITY, 0, key),
                        add(Attributes.KNOCKBACK_RESISTANCE, 0.25, key),
                        add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE, 0.5, key),
                        add(Attributes.BOUNCINESS, 1, key),
                        multiply(Attributes.FRICTION_MODIFIER, 0.05, key),
                        multiply(Attributes.AIR_DRAG_MODIFIER, 0.05, key)
                ),
                false,
                Optional.empty(),
                Optional.empty(),
                SulfurCubeArchetype.DEFAULT_KNOCKBACK_MODIFIERS,
                new SulfurCubeArchetype.SoundSettings(Optional.empty(), Optional.empty(), 0, 1),
                List.of()
        ));
    }
}
