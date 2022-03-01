package org.beetl.core.impl.tag;

import org.beetl.core.runtime.ITagFactory;

/**
 * 标签管理器
 */
public class TagFactoryManager {

    /**
     * 创建一个标签工厂类
     *
     * @param tagClass 标签类型
     * @return 标签工厂
     */
    public static ITagFactory createTagFactory(Class<?> tagClass) {
        return new DefaultTagFactory(tagClass);
    }
}
