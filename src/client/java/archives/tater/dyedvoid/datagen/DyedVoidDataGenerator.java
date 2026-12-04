package archives.tater.dyedvoid.datagen;

import archives.tater.dyedvoid.registry.DyedVoidBlockSounds;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class DyedVoidDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.BLOCK_SOUND_SET, DyedVoidBlockSounds::bootstrap);
	}

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModelGenerator::new);
		pack.addProvider(DVRecipeGenerator.Provider::new);
		pack.addProvider(LangGenerator::new);
		pack.addProvider(SoundsGenerator::new);
		var blockTagGenerator = pack.addProvider(BlockTagGenerator::new);
		pack.addProvider((output, registriesFuture) -> new ItemTagGenerator(output, registriesFuture, blockTagGenerator));
		pack.addProvider(BlockLootTableGenerator::new);
		pack.addProvider(SulfurCubeArchetypeGenerator::new);
		pack.addProvider(BlockSoundGenerator::new);
	}

}
