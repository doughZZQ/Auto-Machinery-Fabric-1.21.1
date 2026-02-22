package washer.test0mod.block.bfs;

import net.minecraft.util.math.Direction;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class InTransitItem {

    /** 剩余路径（对“当前管道”的下一步方向） */
    public final List<Direction> path = new ArrayList<>();

    public InTransitItem(List<Direction> fullPath) {
        this.path.addAll(fullPath);
    }

    public boolean hasNext() {
        return !path.isEmpty();
    }

    public int pathSize() {
        return path.size();
    }

    public Direction getPathElement(int index) {
        return path.get(index);
    }
}

