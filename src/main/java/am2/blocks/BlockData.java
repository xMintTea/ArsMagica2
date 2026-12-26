package am2.blocks;

import net.minecraft.block.Block;

import java.util.Objects;

public class BlockData{
    public final Block block;
    public final int meta;

    public BlockData(Block block, int meta) {
        this.block = block;
        this.meta = meta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BlockData blockData = (BlockData) o;
        return meta == blockData.meta && Objects.equals(block, blockData.block);
    }

    @Override
    public int hashCode() {
        return Objects.hash(block, meta);
    }
}
