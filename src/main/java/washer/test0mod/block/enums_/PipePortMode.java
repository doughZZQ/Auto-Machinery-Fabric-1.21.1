package washer.test0mod.block.enums_;

import net.minecraft.util.StringIdentifiable;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public enum PipePortMode implements StringIdentifiable {
    DISABLED("disabled"), // 不连接
    INPUT("input"),    // 只能输入
    OUTPUT("output"),   // 只能输出
    BOTH("both")      // 双向（默认）
    ;

    private final String name;

    PipePortMode(String name) {
        this.name = name;
    }

    @Override
    public String asString() {
        return name;
    }
}
