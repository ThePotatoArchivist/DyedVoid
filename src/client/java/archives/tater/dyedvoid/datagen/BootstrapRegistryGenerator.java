package archives.tater.dyedvoid.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BootstrapRegistryGenerator extends FabricDynamicRegistryProvider {
    private final Collection<ResourceKey<? extends Registry<?>>> registryKeys;

    public BootstrapRegistryGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, Collection<ResourceKey<? extends Registry<?>>> registryKeys) {
        super(output, registriesFuture);
        this.registryKeys = registryKeys;
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        for (var key : registryKeys)
            entries.addAll(registries.lookupOrThrow(key));
    }

    @Override
    public String getName() {
        return "Bootstrapped Dynamic Registries";
    }

    @SafeVarargs
    public static FabricDataGenerator.Pack.RegistryDependentFactory<BootstrapRegistryGenerator> provider(ResourceKey<? extends Registry<?>>... registryKeys) {
        return (output, registriesFuture) -> new BootstrapRegistryGenerator(output, registriesFuture, List.of(registryKeys));
    }
}
