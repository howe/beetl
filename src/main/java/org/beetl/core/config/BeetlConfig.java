package org.beetl.core.config;

import org.beetl.core.runtime.BeetlRuntime;

/**
 * Beetl 配置类
 *
 * @author z8g
 * @since 2020-09-21
 */
public class BeetlConfig {

    /**
     * 类名
     */
    public interface ClassName {
        /** 默认的错误处理方式 */
        String DEFAULT_ERROR_HANDLER_CLASS_NAME = "org.beetl.core.impl.errorhandler.ConsoleErrorHandler";
        /** 默认的参数名称转换工具 */
        String DEFAULT_ATTRIBUTE_NAME_CONVERT = "org.beetl.core.text.DefaultAttributeNameConvert";
        /** 默认的运行时引擎 */
        String DEFAULT_RUNTIME_ENGINE = "org.beetl.core.FastRuntimeEngine";
        /** 默认的本地调用安全管理器 */
        String DEFAULT_NATIVE_SECURITY_MANAGER = "org.beetl.core.impl.DefaultNativeSecurityManager";
        /** 默认的资源加载器 */
        String DEFAULT_RESOURCE_LOADER = "org.beetl.core.resource.ClasspathResourceLoader";
        /** 默认的kv缓存 */
        String DEFAULT_BEETL_CACHE = "org.beetl.core.impl.cache.DefaultBeetlCache";
    }

    /** DEBUG flag */
    public static final boolean DEBUG = BeetlRuntime.getConfigManager().isDebug();
    /** RELEASE flag */
    public static final boolean RELEASE = BeetlRuntime.getConfigManager().isRelease();
    /** Beetl 版本号 */
    public static final String BEETL_VERSION = BeetlRuntime.getConfigManager().getBeetlVersion();

}
