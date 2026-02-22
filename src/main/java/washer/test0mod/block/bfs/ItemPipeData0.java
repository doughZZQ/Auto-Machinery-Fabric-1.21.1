package washer.test0mod.block.bfs;

import net.minecraft.inventory.Inventory;
import net.minecraft.util.math.Direction;

import java.util.List;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ItemPipeData0 {
    public List<Direction> pathList;
    public Inventory targetInv;

    public ItemPipeData0(List<Direction> pathList, Inventory targetInv) {
        this.pathList = pathList;
        this.targetInv = targetInv;
    }
}
