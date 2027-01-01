package draylar.goml.registry;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

final class GOMLBlockSounds {
    private GOMLBlockSounds() {
    }

    static BlockBehaviour.Properties stoneSound(BlockBehaviour.Properties properties) {
        return properties.sound(BlockSoundSets.STONE);
    }
}
