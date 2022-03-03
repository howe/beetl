/*
 [The "BSD license"]
 Copyright (c) 2011-2020  闲大赋 (李家智)
 All rights reserved.

 Redistribution and use in source and binary forms, with or without
 modification, are permitted provided that the following conditions
 are met:
 1. Redistributions of source code must retain the above copyright
     notice, this list of conditions and the following disclaimer.
 2. Redistributions in binary form must reproduce the above copyright
     notice, this list of conditions and the following disclaimer in the
     documentation and/or other materials provided with the distribution.
 3. The name of the author may not be used to endorse or promote products
     derived from this software without specific prior written permission.

 THIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR
 IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,
 INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT
 NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF
 THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package org.beetl.core;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import org.beetl.core.config.BeetlConfig;
import org.beetl.core.util.TextUtils;
import org.beetl.core.text.HtmlTagConfig;
import org.beetl.core.text.PlaceHolderDelimeter;
import org.beetl.core.text.ScriptDelimeter;
import org.jetbrains.annotations.NotNull;

/**
 * 模板配置，核心文件之一
 *
 * @author xiandafu
 */
public class Configuration implements BeetlConfig {

    /** 模板字符集 */
    String mCharset = BeetlConfig.Default.CHARSET_NAME;

    /** 模板占位起始符号 */
    String mPlaceholderStart = BeetlConfig.Default.PLACEHOLDER_START;
    /** 模板占位结束符号 */
    String mPlaceholderEnd = BeetlConfig.Default.PLACEHOLDER_END;
    /** 模板占位起始符号 */
    String mPlaceholderStart2 = null;
    /** 模板占位结束符号 */
    String mPlaceholderEnd2 = null;

    /** 控制语句起始符号 */
    String mStatementStart = BeetlConfig.Default.STATEMENT_START;
    /** 控制语句结束符号 */
    String mStatementEnd = BeetlConfig.Default.STATEMENT_END;
    /** 控制语句起始符号 */
    String mStatementStart2 = null;
    /** 控制语句结束符号 */
    String mStatementEnd2 = null;

    /** html tag 标识符号 */
    String mHtmlTagFlag = BeetlConfig.Default.HTML_TAG_FLAG;
    /** 是否允许html tag，在web编程中，有可能用到html tag，最好允许 */
    boolean mHtmlTagSupport = BeetlConfig.Default.HTML_TAG_SUPPORT;
    /** HTML标签开始符号 */
    String mHtmlTagStart;
    /** HTML标签结束符号 */
    String mHtmlTagEnd;

    /** 是否允许直接调用class */
    boolean mNativeCall = BeetlConfig.Default.NATIVE_CALL;
    /** 输出模式，默认是字符集输出，改成byte输出提高性能 */
    boolean mDirectByteOutput = BeetlConfig.Default.DIRECT_BYTE_OUTPUT;
    /** 严格mvc应用，只有变态的的人才打开此选项 */
    boolean mMvcStrict = BeetlConfig.Default.MVC_STRICT;

    /** 是否忽略客户端的网络异常 */
    boolean mIgnoreClientIOError = BeetlConfig.Default.IGNORE_CLIENT_IO_ERROR;

    /** 错误处理类 */
    String mErrorHandlerClass = BeetlConfig.Default.ClassName.ERROR_HANDLER;

    /** html 绑定的属性，如&lt;aa var="customer"> */
    String mHtmlTagBindingAttribute = BeetlConfig.Default.TAG_BINDING_ATTRIBUTE;
    /** 属性名称转换的实现类 */
    String mHtmlTagAttributeConvertClass = BeetlConfig.Default.ClassName.ATTRIBUTE_NAME_CONVERT;

    /** 类搜索的包名列表 */
    Set<String> mPkgList = new HashSet<>();

    /** 渲染web 前执行的代码，需要实现WebRenderExt接口，如果为空，则不做操作 */
    String mWebAppExt = null;

    /** html方法和html标签是否使用特殊的定界符，如模板使用简介的@和回车,html 标签和html tag使用<%%> */
    boolean hasFunctionLimiter = false;
    String functionLimiterStart = null;
    String functionLimiterEnd = null;

    // 关于引擎的设置

    /** {@code String engine = "org.beetl.core.DefaultTemplateEngine";} */
    String mEngine = BeetlConfig.Default.ClassName.ENGINE;
    String mNativeSecurityManager = BeetlConfig.Default.ClassName.NATIVE_SECURITY_MANAGER;
    String mResourceLoader = BeetlConfig.Default.ClassName.RESOURCE_LOADER;

    // 扩展资源
    Map<String, String> fnMap = new HashMap<>();
    Map<String, String> fnPkgMap = new HashMap<>();

    Map<String, String> formatMap = new HashMap<>();
    Map<String, String> defaultFormatMap = new HashMap<>(0);
    Set<String> generalVirtualAttributeSet = new HashSet<>();
    Map<String, String> virtualClass = new HashMap<>();
    Map<String, String> tagFactoryMap = new HashMap<>();
    Map<String, String> tagMap = new HashMap<>();
    /** 资源loader配置 */
    Map<String, String> resourceMap = new HashMap<>();

    /** 缓冲数组的长度 */
    int bufferSize = BeetlConfig.Default.BUFFER_SIZE;
    /** buffer元素的个数 */
    int bufferNum = BeetlConfig.Default.BUFFER_NUM;

    /** 模板是否整体使用安全输出功能，如果是，则不存在的值返回空，而不是报错 */
    boolean safeOutput = false;
    /** 使用类来动态决定定界符，而不是通过配置『DELIMITER_PLACEHOLDER_START』 */
    String delimeterClass = null;
    /*保存模板编译结果的缓存*/
    String cacheClass = BeetlConfig.Default.ClassName.CACHE;

    /** 配置文件 */
    Properties ps = null;

    DelimeterHolder pd = null;
    DelimeterHolder sd = null;
    HtmlTagHolder tagConf = null;

    ClassLoader classLoader = Thread.currentThread().getContextClassLoader() != null
            ? Thread.currentThread().getContextClassLoader()
            : Configuration.class.getClassLoader();

    /**
     * 创建一个新的 Configuration 实例
     *
     * @return 一个新的 Configuration 实例
     * @throws IOException 配置文件不存在等情况
     */
    public static Configuration defaultConfiguration() throws IOException {
        return new Configuration();
    }

    /**
     * 构造方法
     *
     * @throws IOException 文件不存在等情况
     */
    public Configuration() throws IOException {
        initDefault();
    }

    /**
     * 构造方法
     *
     * @param classLoader 使用指定的ClassLoader
     * @throws IOException 文件不存在等情况
     * @see "issue: https://gitee.com/xiandafu/beetl/issues/I2AQXA"
     */
    public Configuration(ClassLoader classLoader) throws IOException {
        this.classLoader = classLoader;
        initDefault();
    }

    /**
     * 构造方法
     *
     * @param ps 配置文件
     * @throws IOException 文件不存在等情况
     */
    public Configuration(Properties ps) throws IOException {
        initDefault();
        parseProperties(ps);
    }

    public void build() {
        buildDelimeter();
    }

    private void buildDelimeter() {
        if (TextUtils.isBlank(mPlaceholderStart) || TextUtils.isBlank(mPlaceholderEnd)) {
            throw new IllegalArgumentException("占位符不能为空");
        }

        if (this.mPlaceholderStart2 != null) {
            if (TextUtils.isBlank(mPlaceholderStart2) || TextUtils.isBlank(mPlaceholderEnd2)) {
                throw new IllegalArgumentException("定义了2对占位符配置，但占位符2不能为空");
            }
            pd = new DelimeterHolder(mPlaceholderStart.toCharArray(), mPlaceholderEnd.toCharArray(),
                    mPlaceholderStart2.toCharArray(), mPlaceholderEnd2.toCharArray());
        } else {
            pd = new DelimeterHolder(mPlaceholderStart.toCharArray(), mPlaceholderEnd.toCharArray());
        }

        if (TextUtils.isBlank(mStatementStart)) {
            throw new IllegalArgumentException("定界符起始符号不能为空");
        }
        if (this.mStatementStart2 != null) {
            if (TextUtils.isBlank(mStatementStart2)) {
                throw new IllegalArgumentException("定义了2对定界符配置，但定界符起始符号不能为空");
            }
            sd = new DelimeterHolder(mStatementStart.toCharArray(),
                    mStatementEnd != null
                            ? mStatementEnd.toCharArray()
                            : null,
                    mStatementStart2.toCharArray(),
                    mStatementEnd2 != null
                            ? mStatementEnd2.toCharArray()
                            : null);
        } else {
            sd = new DelimeterHolder(mStatementStart.toCharArray(),
                    mStatementEnd != null
                            ? mStatementEnd.toCharArray()
                            : null);
        }

        tagConf = new HtmlTagHolder(mHtmlTagStart, mHtmlTagEnd, mHtmlTagBindingAttribute, mHtmlTagSupport);
    }

    private void initDefault() throws IOException {
        resetHtmlTag();
        // 总是添加这俩个
        mPkgList.add("java.util.");
        mPkgList.add("java.lang.");
        // beetl默认
        ps = new Properties();
        ps.load(Configuration.class.getResourceAsStream("/org/beetl/core/beetl-default.properties"));
        parseProperties(ps);
        // 应用默认
        // 有问题，在eclipse环境下
        InputStream ins = Configuration.class.getResourceAsStream("/beetl.properties");
        if (ins != null) {
            ps.clear();
            ps.load(ins);
            parseProperties(ps);
        }
    }

    private void resetHtmlTag() {
        mHtmlTagStart = "<" + mHtmlTagFlag;
        mHtmlTagEnd = "</" + mHtmlTagFlag;
    }

    public void add(File file) throws IOException {
        Properties ps = new Properties();
        ps.load(new FileReader(file));
        parseProperties(ps);
    }

    public void add(String resourceAsStreamPath) throws IOException {
        Properties ps = new Properties();
        ps.load(Configuration.class.getResourceAsStream(resourceAsStreamPath));
        parseProperties(ps);
    }

    /**
     * 解析配置文件到类字段中
     *
     * @param ps 配置文件的内容
     */
    protected void parseProperties(Properties ps) {
        Set<Map.Entry<Object, Object>> set = ps.entrySet();
        for (Map.Entry<Object, Object> entry : set) {
            String key = (String) entry.getKey();
            String value = (String) entry.getValue();
            setValue(key, value == null
                    ? null
                    : value.trim());
        }
    }

    protected void setValue(String key, String value) {
        if (key.equalsIgnoreCase(PropertiesKey.KEY_TEMPLATE_CHARSET)) {
            this.mCharset = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMETER_CONFIG)) {
            this.delimeterClass = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_PLACEHOLDER_START)) {
            this.mPlaceholderStart = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_PLACEHOLDER_END)) {
            this.mPlaceholderEnd = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_STATEMENT_START)) {
            this.mStatementStart = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_STATEMENT_END)) {
            this.mStatementEnd = (TextUtils.isEmpty(value) || TextUtils.equals(value, "null"))
                    ? null
                    : value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_PLACEHOLDER_START2)) { // 第二组定界符号
            this.mPlaceholderStart2 = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_PLACEHOLDER_END2)) {
            this.mPlaceholderEnd2 = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_STATEMENT_START2)) {
            this.mStatementStart2 = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DELIMITER_STATEMENT_END2)) {
            this.mStatementEnd2 = (TextUtils.isBlank(value) || TextUtils.equals(value, "null"))
                    ? null
                    : value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_NATIVE_CALL)) {
            this.mNativeCall = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_SAFE_OUTPUT)) {
            this.safeOutput = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_IGNORE_CLIENT_IO_ERROR)) {
            this.mIgnoreClientIOError = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_DIRECT_BYTE_OUTPUT)) {
            this.mDirectByteOutput = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_ERROR_HANDLER)) {
            this.mErrorHandlerClass = (TextUtils.isBlank(value) || value.equals("null"))
                    ? null
                    : value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_WEBAPP_EXT)) {
            this.mWebAppExt = TextUtils.isEmpty(value)
                    ? null
                    : value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_MVC_STRICT)) {
            this.mMvcStrict = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_HTML_TAG_SUPPORT)) {
            this.mHtmlTagSupport = Boolean.parseBoolean(value);
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_HTML_TAG_ATTR_CONVERT)) {
            if (!TextUtils.isBlank(value)) {
                this.mHtmlTagAttributeConvertClass = value;
            }
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_HTML_TAG_FLAG)) {
            this.mHtmlTagFlag = value;
            resetHtmlTag();
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_HTML_TAG_BINDING_ATTRIBUTE)) {
            this.mHtmlTagBindingAttribute = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_IMPORT_PACKAGE)) {
            this.mPkgList.addAll(Arrays.asList(TextUtils.split(value, ",|;")));
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_ENGINE)) {
            this.mEngine = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_NATIVE_SECUARTY_MANAGER)) {
            this.mNativeSecurityManager = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_RESOURCE_LOADER)) {
            this.mResourceLoader = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_RESOURCE_LOADER)) {
            this.mResourceLoader = value;
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_BUFFER_MAX_SIZE)) {
            this.bufferSize = Integer.parseInt(value);
            if (bufferSize < BeetlConfig.Default.BUFFER_MIN_SIZE) {
                throw new IllegalStateException("GLOBAL." + PropertiesKey.KEY_BUFFER_MAX_SIZE
                        + " 配置不能小于" + BeetlConfig.Default.BUFFER_MIN_SIZE);
            }
        } else if (key.equalsIgnoreCase(PropertiesKey.KEY_BUFFER_NUM)) {
            this.bufferNum = Integer.parseInt(value);
        } else {
            // 扩展
            if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.FN_DOT)) {
                String fn = checkValue(value);
                if (fn != null) {
                    this.fnMap.put(getExtName(key), fn);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.FNP_DOT)) {
                String fnPkg = checkValue(value);
                if (fnPkg != null) {
                    this.fnPkgMap.put(getExtName(key), fnPkg);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.FT_DOT)) {
                String format = checkValue(value);
                if (format != null) {
                    this.formatMap.put(getExtName(key), format);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.FTC_DOT)) {
                String defaultFormat = checkValue(value);
                if (value != null) {
                    this.defaultFormatMap.put(getExtName(key), defaultFormat);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.VIRTUAL_DOT)) {
                String virtual = checkValue(value);
                if (virtual != null) {
                    this.virtualClass.put(getExtName(key), virtual);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.GENERAL_VIRTUAL_DOT)) {
                this.generalVirtualAttributeSet.addAll(Arrays.asList(TextUtils.split(value, ";")));
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.TAG_DOT)) {
                String tag = checkValue(value);
                if (tag != null) {
                    this.tagMap.put(getExtName(key), tag);
                }
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.TAGF_DOT)) {
                this.tagFactoryMap.put(getExtName(key), value);
            } else if (TextUtils.startsWithIgnoreCase(key, PropertiesKey.Prefix.RESOURCE_DOT)) {
                this.resourceMap.put(getExtName(key), value);
            } else if (key.equalsIgnoreCase(PropertiesKey.KEY_CACHE)) {
                this.cacheClass = value;
            }
        }

    }

    protected String checkValue(String value) {
        String[] vals = TextUtils.split(value, TextUtils.COMMA);
        if (vals.length == 1) {
            return value;
        }
        String cls = vals[1];
        try {
            // 如果此类不存在，则不加入配置
            Class.forName(cls, false, classLoader);
        } catch (ClassNotFoundException e) {
            return null;
        }
        return vals[0];
    }

    private static String getExtName(@NotNull String key) {
        return key.substring(key.indexOf(TextUtils.DOT) + 1);
    }

    public int getIntProperty(String name, int defaultValue) {
        String value = this.ps.getProperty(name.toUpperCase());
        if (value == null) {
            value = this.ps.getProperty(name.toLowerCase());
        }
        if (value == null) {
            return defaultValue;
        }
        return Integer.parseInt(value.trim());
    }

    // =================================================================================================================
    //                                          getter / setter 方法
    // =================================================================================================================

    public String getCharset() {
        return mCharset;
    }

    public String getPlaceholderStart() {
        return mPlaceholderStart;
    }

    public void setPlaceholderStart(String placeholderStart) {
        this.mPlaceholderStart = placeholderStart;
    }

    public String getPlaceholderEnd() {
        return mPlaceholderEnd;
    }

    public void setPlaceholderEnd(String placeholderEnd) {
        this.mPlaceholderEnd = placeholderEnd;
    }

    public String getStatementStart() {
        return mStatementStart;
    }

    public void setStatementStart(String statementStart) {
        this.mStatementStart = statementStart;
    }

    public String getStatementEnd() {
        return mStatementEnd;
    }

    public void setStatementEnd(String statementEnd) {
        this.mStatementEnd = statementEnd;
    }

    public String getPlaceholderStart2() {
        return mPlaceholderStart2;
    }

    public void setPlaceholderStart2(String placeholderStart2) {
        this.mPlaceholderStart2 = placeholderStart2;
    }

    public String getPlaceholderEnd2() {
        return mPlaceholderEnd2;
    }

    public void setPlaceholderEnd2(String placeholderEnd2) {
        this.mPlaceholderEnd2 = placeholderEnd2;
    }

    public String getStatementStart2() {
        return mStatementStart2;
    }

    public void setStatementStart2(String statementStart2) {
        this.mStatementStart2 = statementStart2;
    }

    public String getStatementEnd2() {
        return mStatementEnd2;
    }

    public void setStatementEnd2(String statementEnd2) {
        this.mStatementEnd2 = statementEnd2;
    }

    public String getHtmlTagFlag() {
        return mHtmlTagFlag;
    }

    public void setHtmlTagFlag(String htmlTagFlag) {
        this.mHtmlTagFlag = htmlTagFlag;
    }

    public DelimeterHolder getPlaceHolderDelimeter() {
        return pd;
    }

    public DelimeterHolder getScriptDelimeter() {
        return sd;
    }

    public HtmlTagHolder getTagConf() {
        return tagConf;
    }

    public void setTagConf(HtmlTagHolder tagConf) {
        this.tagConf = tagConf;
    }

    public boolean isHtmlTagSupport() {
        return mHtmlTagSupport;
    }

    public void setHtmlTagSupport(boolean isHtmlTagSupport) {
        this.mHtmlTagSupport = isHtmlTagSupport;
    }

    public boolean isNativeCall() {
        return mNativeCall;
    }

    public void setNativeCall(boolean nativeCall) {
        this.mNativeCall = nativeCall;
    }

    public boolean isDirectByteOutput() {
        return mDirectByteOutput;
    }

    public void setDirectByteOutput(boolean directByteOutput) {
        this.mDirectByteOutput = directByteOutput;
    }

    public boolean isMvcStrict() {
        return mMvcStrict;
    }

    public void setMvcStrict(boolean isStrict) {
        this.mMvcStrict = isStrict;
    }

    public String getHtmlTagStart() {
        return mHtmlTagStart;
    }

    public void setHtmlTagStart(String htmlTagStart) {
        this.mHtmlTagStart = htmlTagStart;
    }

    public String getHtmlTagEnd() {
        return mHtmlTagEnd;
    }

    public void setHtmlTagEnd(String htmlTagEnd) {
        this.mHtmlTagEnd = htmlTagEnd;
    }

    public String getHtmlTagBindingAttribute() {
        return mHtmlTagBindingAttribute;
    }

    public void setHtmlTagBindingAttribute(String htmlTagBindingAttribute) {
        this.mHtmlTagBindingAttribute = htmlTagBindingAttribute;
    }

    public String getHtmlTagAttributeConvertClass() {
        return mHtmlTagAttributeConvertClass;
    }

    public void setHtmlTagAttributeConvertClass(String htmlTagAttributeConvertClass) {
        this.mHtmlTagAttributeConvertClass = htmlTagAttributeConvertClass;
    }

    public void setCharset(String charset) {
        this.mCharset = charset;
    }

    public Set<String> getPkgList() {
        return mPkgList;
    }

    public void addPkg(String pkg) {
        this.mPkgList.add(pkg.concat("."));
    }

    public void setPkgList(Set<String> pkgList) {
        this.mPkgList = pkgList;
    }

    public String getEngine() {
        return mEngine;
    }

    public void setEngine(String engine) {
        this.mEngine = engine;
    }

    public String getNativeSecurityManager() {
        return mNativeSecurityManager;
    }

    public void setNativeSecurityManager(String nativeSecurityManager) {
        this.mNativeSecurityManager = nativeSecurityManager;
    }

    public String getWebAppExt() {
        return mWebAppExt;
    }

    public void setWebAppExt(String webAppExt) {
        this.mWebAppExt = webAppExt;
    }

    public boolean isIgnoreClientIOError() {
        return mIgnoreClientIOError;
    }

    public void setIgnoreClientIOError(boolean isIgnoreClientIOError) {
        this.mIgnoreClientIOError = isIgnoreClientIOError;
    }

    public String getErrorHandlerClass() {
        return mErrorHandlerClass;
    }

    public void setErrorHandlerClass(String errorHandlerClass) {
        this.mErrorHandlerClass = errorHandlerClass;
    }

    public Map<String, String> getFnMap() {
        return fnMap;
    }

    public void setFnMap(Map<String, String> fnMap) {
        this.fnMap = fnMap;
    }

    public Map<String, String> getFnPkgMap() {
        return fnPkgMap;
    }

    public void setFnPkgMap(Map<String, String> fnPkgMap) {
        this.fnPkgMap = fnPkgMap;
    }

    public Map<String, String> getFormatMap() {
        return formatMap;
    }

    public void setFormatMap(Map<String, String> formatMap) {
        this.formatMap = formatMap;
    }

    public Map<String, String> getDefaultFormatMap() {
        return defaultFormatMap;
    }

    public void setDefaultFormatMap(Map<String, String> defaultFormatMap) {
        this.defaultFormatMap = defaultFormatMap;
    }

    public Set<String> getGeneralVirtualAttributeSet() {
        return generalVirtualAttributeSet;
    }

    public void setGeneralVirtualAttributeSet(Set<String> generalVirtualAttributeSet) {
        this.generalVirtualAttributeSet = generalVirtualAttributeSet;
    }

    public Map<String, String> getVirtualClass() {
        return virtualClass;
    }

    public void setVirtualClass(Map<String, String> virtualClass) {
        this.virtualClass = virtualClass;
    }

    public Map<String, String> getTagFactoryMap() {
        return tagFactoryMap;
    }

    public void setTagFactoryMap(Map<String, String> tagFactoryMap) {
        this.tagFactoryMap = tagFactoryMap;
    }

    public Map<String, String> getTagMap() {
        return tagMap;
    }

    public void setTagMap(Map<String, String> tagMap) {
        this.tagMap = tagMap;
    }

    public String getProperty(String name) {
        return this.ps.getProperty(name);
    }

    public String getResourceLoader() {
        return mResourceLoader;
    }

    public void setResourceLoader(String resourceLoader) {
        this.mResourceLoader = resourceLoader;
    }

    public Map<String, String> getResourceMap() {
        return resourceMap;
    }

    public void setResourceMap(Map<String, String> resourceMap) {
        this.resourceMap = resourceMap;
    }

    public Properties getPs() {
        return ps;
    }

    public void setPs(Properties ps) {
        this.ps = ps;
    }

    public boolean isSafeOutput() {
        return safeOutput;
    }

    public void setSafeOutput(boolean safeOutput) {
        this.safeOutput = safeOutput;
    }

    public String getDelimeterClass() {
        return delimeterClass;
    }

    public void setDelimeterClass(String delimeterClass) {
        this.delimeterClass = delimeterClass;
    }

    public String getCacheClass() {
        return cacheClass;
    }

    public void setCacheClass(String cacheClass) {
        this.cacheClass = cacheClass;
    }

    public static class HtmlTagHolder {
        String htmlTagStart = "<#";
        String htmlTagEnd = "</#";
        String htmlTagBindingAttribute = BeetlConfig.Default.TAG_BINDING_ATTRIBUTE;
        boolean support = true;

        public HtmlTagHolder() {
            //默认
        }

        public HtmlTagHolder(String htmlTagStart, String htmlTagEnd, String htmlTagBindingAttribute, boolean support) {
            this.htmlTagStart = htmlTagStart;
            this.htmlTagEnd = htmlTagEnd;
            this.htmlTagBindingAttribute = htmlTagBindingAttribute;
            this.support = support;
        }

        public boolean isSupport() {
            return support;
        }

        public HtmlTagConfig create() {
            return new HtmlTagConfig(htmlTagStart, htmlTagEnd, htmlTagBindingAttribute);
        }

    }

    public static class DelimeterHolder {
        char[] start;
        char[] end;
        char[] start1;
        char[] end1;

        public DelimeterHolder(char[] start, char[] end) {
            this.start = start;
            this.end = end;
        }

        public DelimeterHolder(char[] start, char[] end, char[] start1, char[] end1) {
            this.start = start;
            this.end = end;
            this.start1 = start1;
            this.end1 = end1;
        }

        public PlaceHolderDelimeter createPhd() {
            return start1 == null
                    ? new PlaceHolderDelimeter(start, end)
                    : new PlaceHolderDelimeter(start, end, start1, end1);
        }

        public ScriptDelimeter createSd() {
            return start1 == null
                    ? new ScriptDelimeter(start, end)
                    : new ScriptDelimeter(start, end, start1, end1);
        }

    }

}
