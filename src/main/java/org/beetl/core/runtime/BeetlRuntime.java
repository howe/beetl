package org.beetl.core.runtime;

import org.beetl.core.GroupTemplate;
import org.beetl.core.impl.DefaultAttributeAccessManager;
import org.beetl.core.impl.DefaultBeetlConfigManager;
import org.beetl.core.impl.DefaultBeetlMemoryManager;
import org.beetl.core.impl.cache.DefaultBeetlCacheFactory;
import org.beetl.core.impl.json.DefaultJsonToolManager;
import org.beetl.core.impl.tag.TagFactoryManager;
import org.beetl.core.impl.text.DefaultAttributeNameConvert;
import org.jetbrains.annotations.NotNull;

/**
 * Beetl运行时，用于获取各种运行时
 */
public class BeetlRuntime {

    /**
     * 获取Beetl的运行时配置信息
     *
     * @return Beetl的运行时配置信息
     */
    public static IBeetlConfigManager getConfigManager() {
        return DefaultBeetlConfigManager.get();
    }

    /**
     * 获取Beetl的运行时内存管理器
     *
     * @return Beetl的运行时内存管理器
     */
    public static IBeetlMemoryManager getMemoryManager() {
        return DefaultBeetlMemoryManager.get();
    }

    /**
     * 获取缓存实例
     *
     * @return 返回一个默认的实现
     */
    public static IBeetlCache getCache() {
        return DefaultBeetlCacheFactory.defaultCache();
    }

    /**
     * 获取缓存实例
     *
     * @param className 全限定类名
     * @return 根据类名加载缓存类，返回其实例
     * @see org.beetl.core.impl.cache.NoCache
     * @see org.beetl.core.impl.cache.LRUBeetlCache
     * @see org.beetl.core.impl.cache.CaffeineCache
     */
    public static IBeetlCache getCache(String className) {
        return DefaultBeetlCacheFactory.loadCache(className);
    }

    /**
     * 返回一个 DefaultAttributeAccessManager 的实现
     *
     * @return DefaultAttributeAccessManager 的实现
     */
    @NotNull
    public static IAttributeAccessManager getAttributeAccessManager() {
        return DefaultAttributeAccessManager.getInstance();
    }

    /**
     * 根据标签类型，返回一个标签工厂实例
     *
     * @param tagClass 标签类型
     * @return 工厂实例
     */
    public static ITagFactory newTagFactory(Class<?> tagClass) {
        return TagFactoryManager.createTagFactory(tagClass);
    }

    /**
     * 获取JSON序列化工具的实例
     *
     * @return JSON序列化工具的实例
     */
    public static IJsonTool getJsonTool() {
        return DefaultJsonToolManager.getJsonTool();
    }

    /**
     * 获取属性名称转换的一个实现类
     *
     * @return 属性名称转换的实现类
     */
    public static IAttributeNameConvert getAttributeNameConvert(GroupTemplate groupTemplate) {
        return groupTemplate == null
                ? new DefaultAttributeNameConvert()
                : groupTemplate.getHtmlTagAttrNameConvert();
    }
}
