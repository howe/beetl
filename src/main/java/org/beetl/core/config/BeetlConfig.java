package org.beetl.core.config;

import org.beetl.core.runtime.BeetlRuntime;

/**
 * Beetl 配置类
 *
 * @author z8g
 * @since 2020-09-21
 */
public interface BeetlConfig {

    /** 点号 */
    String DOT = ".";
    /** 脚本的回车符，antlr解析会忽略掉 */
    char CR1 = '\n';
    /** 英文逗号 */
    String COMMA = ",";

    /**
     * 约定不变的文件路径
     */
    interface Path {
        /** 路径 - 默认的配置(较全) */
        String BEETL_DEFAULT_PROPERTIES = "/org/beetl/core/beetl-default.properties";
        /** 路径 - 用户自定义的配置(用于覆盖) */
        String BEETL_PROPERTIES = "/beetl.properties";
    }

    /**
     * 例如 beetl-default.properties 文件内的 key
     */
    interface PropertiesKey {

        // —————————————— key: TAG.XXX ————————————————
        String KEY_HTML_TAG = "htmltag";
        String KEY_HTML_TAG_VAR = "htmltagvar";
        String KEY_HTML_TAG_EXPORT = "htmltagexport";
        String KEY_HTML_TAG_ROOT_EXPORT = "htmltagRootExport";

        // ————————————— key: tag 属性 ———————————————————
        String KEY_TAG_ROOT = "tagRoot";
        String KEY_TAG_SUFFIX = "tagSuffix";
        String KEY_TAG_BODY = "tagBody";

        /**
         * key的前缀，使用点号分隔
         */
        interface Prefix {
            String FN_DOT = "FN" + DOT;
            String FNP_DOT = "FNP" + DOT;
            String FT_DOT = "FT" + DOT;
            String FTC_DOT = "FTC" + DOT;
            String VIRTUAL_DOT = "VIRTUAL" + DOT;
            String GENERAL_VIRTUAL_DOT = "GENERAL_VIRTUAL" + DOT;
            String TAG_DOT = "TAG" + DOT;
            String TAGF_DOT = "TAGF" + DOT;
            String RESOURCE_DOT = "RESOURCE" + DOT;
        }


        String KEY_DELIMITER_PLACEHOLDER_START = "DELIMITER_PLACEHOLDER_START";
        String KEY_DELIMITER_PLACEHOLDER_END = "DELIMITER_PLACEHOLDER_END";
        String KEY_DELIMITER_STATEMENT_START = "DELIMITER_STATEMENT_START";
        String KEY_DELIMITER_STATEMENT_END = "DELIMITER_STATEMENT_END";
        String KEY_DELIMITER_PLACEHOLDER_START2 = "DELIMITER_PLACEHOLDER_START2";
        String KEY_DELIMITER_PLACEHOLDER_END2 = "DELIMITER_PLACEHOLDER_END2";
        String KEY_DELIMITER_STATEMENT_START2 = "DELIMITER_STATEMENT_START2";
        String KEY_DELIMITER_STATEMENT_END2 = "DELIMITER_STATEMENT_END2";
        String KEY_NATIVE_CALL = "NATIVE_CALL";
        String KEY_IGNORE_CLIENT_IO_ERROR = "IGNORE_CLIENT_IO_ERROR";
        String KEY_DIRECT_BYTE_OUTPUT = "DIRECT_BYTE_OUTPUT";
        String KEY_TEMPLATE_ROOT = "TEMPLATE_ROOT";
        String KEY_TEMPLATE_CHARSET = "TEMPLATE_CHARSET";
        String KEY_ERROR_HANDLER = "ERROR_HANDLER";
        String KEY_MVC_STRICT = "MVC_STRICT";
        String KEY_WEBAPP_EXT = "WEBAPP_EXT";
        String KEY_HTML_TAG_SUPPORT = "HTML_TAG_SUPPORT";
        String KEY_HTML_TAG_FLAG = "HTML_TAG_FLAG";
        String KEY_HTML_TAG_ATTR_CONVERT = "HTML_TAG_ATTR_CONVERT";
        String KEY_IMPORT_PACKAGE = "IMPORT_PACKAGE";
        String KEY_ENGINE = "ENGINE";
        String KEY_NATIVE_SECUARTY_MANAGER = "NATIVE_SECUARTY_MANAGER";
        String KEY_RESOURCE_LOADER = "RESOURCE_LOADER";
        String KEY_HTML_TAG_BINDING_ATTRIBUTE = "HTML_TAG_BINDING_ATTRIBUTE";

        String KEY_BUFFER_MAX_SIZE = "buffer.maxSize";
        String KEY_BUFFER_NUM = "buffer.num";

        String KEY_SAFE_OUTPUT = "SAFE_OUTPUT";
        String KEY_DELIMETER_CONFIG = "DELIMETER_CONFIG";

        String KEY_CACHE = "CACHE";
        String KEY_CACHE_SIZE = "cache.size";
        String KEY_CACHE_DURATION = "cache.duration";

        /** RESOURCE.root = / */
        String KEY_RESOURCE_ROOT = "root";
        /** RESOURCE.autoCheck = TRUE */
        String KEY_RESOURCE_AUTO_CHECK = "autoCheck";
        /** RESOURCE.functionRoot = functions */
        String KEY_RESOURCE_FUNCTION_ROOT = "functionRoot";
        /** RESOURCE.functionSuffix */
        String KEY_RESOURCE_FUNCTION_SUFFIX = "functionSuffix";
        /** RESOURCE.tagRoot = htmltag */
        String KEY_RESOURCE_TAG_ROOT = "tagRoot";
        /** RESOURCE.tagSuffix = tag */
        String KEY_RESOURCE_TAG_SUFFIX = "tagSuffix";
        /** RESOURCE.charset */
        String KEY_RESOURCE_CHARSET = "charset";
    }

    /**
     * 默认值
     */
    interface Default {

        /** 默认值 - 模板字符集 */
        String CHARSET_NAME = "UTF-8";
        /** 默认值 - 模板占位开始符号 */
        String PLACEHOLDER_START = "${";
        /** 默认值 - 模板占位结束符号 */
        String PLACEHOLDER_END = "}";
        /** 默认值 - 语句开始符号 */
        String STATEMENT_START = "<%";
        /** 默认值 - 语句结束符号 */
        String STATEMENT_END = "%>";
        /** 默认值 - tag 标识符号 */
        String HTML_TAG_FLAG = "#";
        /** 默认值 - 是否支持tag */
        boolean HTML_TAG_SUPPORT = false;
        /** 默认值 - 是否支持nativeCall */
        boolean NATIVE_CALL = false;
        /** 默认值 - 是否使用字节形式输出 */
        boolean DIRECT_BYTE_OUTPUT = false;
        /** 默认值 - 是否严格mvc应用 */
        boolean MVC_STRICT = false;
        /** 默认值 - 是否忽略客户端的网络异常 */
        boolean IGNORE_CLIENT_IO_ERROR = true;
        /** 默认值 - 绑定属性 */
        String TAG_BINDING_ATTRIBUTE = "var";

        /** 默认值 - 缓冲数组长度不能小于 256 */
        int BUFFER_MIN_SIZE = 256;
        /** 默认值 - 每个 buffer 元素的长度 */
        int BUFFER_SIZE = 4096;
        /** 默认值 - buffer 元素的个数 */
        int BUFFER_NUM = 64;
        /** 默认值 - cache.size */
        int CACHE_SIZE = 256;

        /**
         * 类名
         */
        interface ClassName {

            // —————————————————————— 以下为核心包 ——————————————————————————

            /** 默认的错误处理方式 */
            String ERROR_HANDLER = "org.beetl.core.impl.errorhandler.ConsoleErrorHandler";
            /** 默认的参数名称转换工具 */
            String ATTRIBUTE_NAME_CONVERT = "org.beetl.core.impl.text.DefaultAttributeNameConvert";
            /** 默认的运行时引擎 */
            String ENGINE = "org.beetl.core.impl.engine.FastRuntimeEngine";
            /** 默认的本地调用安全管理器 */
            String NATIVE_SECURITY_MANAGER = "org.beetl.core.impl.DefaultNativeSecurityManager";
            /** 默认的资源加载器 */
            String RESOURCE_LOADER = "org.beetl.core.impl.resource.ClasspathResourceLoader";
            /** 默认的kv缓存 */
            String CACHE = "org.beetl.core.impl.cache.DefaultBeetlCache";

            // —————————————————————— 以下为扩展包 ——————————————————————————

            /** 内置的数字格式化函数 */
            String NUMBER_FORMAT = "org.beetl.ext.format.NumberFormat";
        }
    }

    /** DEBUG flag */
    boolean DEBUG = BeetlRuntime.getConfigManager().isDebug();
    /** RELEASE flag */
    boolean RELEASE = BeetlRuntime.getConfigManager().isRelease();
    /** Beetl 版本号 */
    String BEETL_VERSION = BeetlRuntime.getConfigManager().getBeetlVersion();

}
