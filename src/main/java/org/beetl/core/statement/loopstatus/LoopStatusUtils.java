package org.beetl.core.statement.loopstatus;

import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;

/**
 * 循环状态工具
 */
public class LoopStatusUtils {

    /**
     * 根据 Object 返回一个 ILoopStatus 的实现
     *
     * @param o 任意对象
     * @return 循环状态
     */
    public static ILoopStatus getLoopStatusImpl(Object o) {
        if (o instanceof Collection) {
            return new GeneralLoopStatus((Collection) o);
        } else if (o instanceof Map) {
            return new GeneralLoopStatus((Map) o);
        } else if (o instanceof Iterable) {
            return new IteratorLoopStatus(((Iterable) o).iterator());
        } else if (o instanceof Iterator) {
            return new IteratorLoopStatus((Iterator) o);
        } else if (o.getClass().isArray()) {
            return new GeneralLoopStatus(o, o.getClass().getComponentType().isPrimitive());
        } else if (o instanceof Enumeration) {
            return new GeneralLoopStatus((Enumeration) o);
        } else {
//            throw new RuntimeException("Object:" + o.getClass() + " 不能使用在For循环里");
            return null;
        }
    }
}
