package org.beetl.core.config;

import org.beetl.core.runtime.BeetlRuntime;
import org.beetl.core.util.TextUtils;

/**
 * Beetl 配置类
 *
 * @author z8g
 * @since 2020-09-21
 */
public class BeetlConfig {

    /**
     * 例如 beetl-default.properties 文件内的 key
     */
    public interface PropertiesKey {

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
            String FN_DOT = "FN" + TextUtils.DOT;
            String FNP_DOT = "FNP" + TextUtils.DOT;
            String FT_DOT = "FT" + TextUtils.DOT;
            String FTC_DOT = "FTC" + TextUtils.DOT;
            String VIRTUAL_DOT = "VIRTUAL" + TextUtils.DOT;
            String GENERAL_VIRTUAL_DOT = "GENERAL_VIRTUAL" + TextUtils.DOT;
            String TAG_DOT = "TAG" + TextUtils.DOT;
            String TAGF_DOT = "TAGF" + TextUtils.DOT;
            String RESOURCE_DOT = "RESOURCE" + TextUtils.DOT;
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
    }

    /**
     * 默认值
     */
    public interface Default {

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
        String TAG_FLAG = "#";
        /** 默认值 - 是否支持tag */
        boolean TAG_ENABLE = false;
        /** 默认值 - 是否支持nativeCall */
        boolean NATIVE_CALL_ENABLE = false;
        /** 默认值 - 是否使用字节形式输出 */
        boolean DIRECT_BYTE_OUTPUT_ENABLE = false;
        /** 默认值 - 是否严格mvc应用 */
        boolean STRICT_ENABLE = false;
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

        /**
         * 类名
         */
        interface ClassName {
            /** 默认的错误处理方式 */
            String DEFAULT_ERROR_HANDLER_CLASS_NAME = "org.beetl.core.impl.errorhandler.ConsoleErrorHandler";
            /** 默认的参数名称转换工具 */
            String DEFAULT_ATTRIBUTE_NAME_CONVERT = "org.beetl.core.impl.text.DefaultAttributeNameConvert";
            /** 默认的运行时引擎 */
            String DEFAULT_RUNTIME_ENGINE = "org.beetl.core.impl.engine.FastRuntimeEngine";
            /** 默认的本地调用安全管理器 */
            String DEFAULT_NATIVE_SECURITY_MANAGER = "org.beetl.core.impl.DefaultNativeSecurityManager";
            /** 默认的资源加载器 */
            String DEFAULT_RESOURCE_LOADER = "org.beetl.core.impl.resource.ClasspathResourceLoader";
            /** 默认的kv缓存 */
            String DEFAULT_BEETL_CACHE = "org.beetl.core.impl.cache.DefaultBeetlCache";
            /** 内置的数字格式化函数 */
            String DEFAULT_NUMBER_FORMAT = "org.beetl.ext.format.NumberFormat";
        }
    }

    /** DEBUG flag */
    public static final boolean DEBUG = BeetlRuntime.getConfigManager().isDebug();
    /** RELEASE flag */
    public static final boolean RELEASE = BeetlRuntime.getConfigManager().isRelease();
    /** Beetl 版本号 */
    public static final String BEETL_VERSION = BeetlRuntime.getConfigManager().getBeetlVersion();

}
