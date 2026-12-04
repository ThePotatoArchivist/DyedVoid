package archives.tater.dyedvoid.datagen;

import archives.tater.dyedvoid.DyedVoid;
import archives.tater.dyedvoid.registry.DyedVoidSounds;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

import static net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder.RegistrationBuilder.ofFile;

public class SoundsGenerator extends FabricSoundsProvider {
    public SoundsGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(DyedVoidSounds.FILL_VOID_BOTTLE, SoundTypeBuilder.of(DyedVoidSounds.FILL_VOID_BOTTLE)
                .sound(ofFile(DyedVoid.id("fill_void1")))
                .sound(ofFile(DyedVoid.id("fill_void2")))
        );
        exporter.add(DyedVoidSounds.VOID_BLOCK_PLACE, SoundTypeBuilder.of()
                .sound(ofFile(Identifier.withDefaultNamespace("block/beacon/ambient")))
        );
    }

    @Override
    public String getName() {
        return "sounds.json";
    }
}
